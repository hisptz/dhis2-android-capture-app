package org.dhis2.mobile.omrocr.ui.viewmodel

import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.dhis2.mobile.omrocr.domain.CountScannedValueChanges
import org.dhis2.mobile.omrocr.domain.GetFormSections
import org.dhis2.mobile.omrocr.domain.GetNotEditableReason
import org.dhis2.mobile.omrocr.domain.OmrTargetProblem
import org.dhis2.mobile.omrocr.domain.ReadScannedForm
import org.dhis2.mobile.omrocr.domain.SaveScannedValues
import org.dhis2.mobile.omrocr.model.DataSetNotEditableException
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.FormScanResult
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.dhis2.mobile.omrocr.omr.reader.RefusalReason
import org.dhis2.mobile.omrocr.omr.reader.SectionNotReadableException
import org.dhis2.mobile.omrocr.ui.state.FormScanStep
import org.dhis2.mobile.omrocr.ui.state.SaveError
import org.mockito.kotlin.mock
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormScanViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private val processor = FakeFormImageProcessor()
    private val configRepository = FakeConfigRepository()
    private val sectionsRepository = FakeSectionsRepository()
    private val valuesRepository = FakeScannedValuesRepository()
    private val targetsChecker = FakeTargetsChecker()

    private val parameters =
        FormScanParameters(
            dataSetUid = "dataSetUid",
            dataSetName = "Data set",
            organisationUnitUid = "orgUnitUid",
            periodId = "202611",
            attributeOptionComboUid = "aocUid",
        )

    private val sectionA = FormSection(uid = "sectionA", displayName = "Section A")
    private val sectionB = FormSection(uid = "sectionB", displayName = "Section B")

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel() =
        FormScanViewModel(
            parameters = parameters,
            getFormSections =
                GetFormSections(
                    repository = sectionsRepository,
                    configRepository = configRepository,
                    targetsChecker = targetsChecker,
                ),
            readScannedForm = ReadScannedForm(configRepository = configRepository, formImageProcessor = processor),
            saveScannedValues = SaveScannedValues(repository = valuesRepository),
            countScannedValueChanges = CountScannedValueChanges(repository = valuesRepository),
            getNotEditableReason = GetNotEditableReason(repository = valuesRepository),
        )

    private fun value(
        dataElementUid: String,
        value: String,
    ) = ScannedDataValue(dataElementUid = dataElementUid, categoryOptionComboUid = "cocUid", value = value)

    private fun result(vararg values: ScannedDataValue) = FormScanResult(previewImage = mock<ImageBitmap>(), values = values.toList())

    private fun TestScope.sectionViewModel(): FormScanViewModel {
        sectionsRepository.sections = listOf(sectionA, sectionB)
        val viewModel = createViewModel()
        advanceUntilIdle()
        return viewModel
    }

    private fun TestScope.scanSection(
        viewModel: FormScanViewModel,
        sectionUid: String,
        scanResult: FormScanResult,
    ) {
        processor.results.addLast(scanResult)
        viewModel.onCaptureSectionClick(sectionUid)
        viewModel.onImageCaptured(mock())
        advanceUntilIdle()
    }

    private fun TestScope.collectExit(viewModel: FormScanViewModel): List<Unit> {
        val exits = mutableListOf<Unit>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { viewModel.exit.collect { exits.add(it) } }
        return exits
    }

    @Test
    fun `data set without sections starts the single photo flow`() =
        runTest(testDispatcher) {
            val viewModel = createViewModel()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertEquals(FormScanStep.Camera(null), state.step)
            assertEquals("Data set", state.dataSetName)
            assertFalse(state.isLoadingSections)
            assertFalse(state.hasSections)
        }

    @Test
    fun `sections repository failure falls back to the single photo flow`() =
        runTest(testDispatcher) {
            sectionsRepository.failure = IllegalStateException("boom")

            val viewModel = createViewModel()
            advanceUntilIdle()

            assertEquals(FormScanStep.Camera(null), viewModel.uiState.value.step)
            assertFalse(viewModel.uiState.value.isLoadingSections)
        }

    @Test
    fun `a form whose ids do not fit the data set shows the setup error and back exits`() =
        runTest(testDispatcher) {
            configRepository.pages = listOf(sectionA)
            configRepository.idSet = Dhis2IdSet(name = "Form", dataSetUid = "dataSetUid", targets = emptyMap())
            targetsChecker.problems = listOf(OmrTargetProblem("A | Row", Dhis2Target("de", "coc"), OmrTargetProblem.Reason.GREYED_FIELD))
            val viewModel = createViewModel()
            val exits = collectExit(viewModel)
            advanceUntilIdle()

            assertEquals(FormScanStep.ScanSetupMismatch, viewModel.uiState.value.step)
            assertFalse(viewModel.uiState.value.hasSections)

            viewModel.onBack()

            assertEquals(1, exits.size)
        }

    @Test
    fun `data set with sections shows the section list in order without scans`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()

            val state = viewModel.uiState.value
            assertEquals(FormScanStep.SectionList, state.step)
            assertEquals(listOf(sectionA, sectionB), state.sections.map { it.section })
            assertTrue(state.sections.all { it.scan == null })
        }

    @Test
    fun `single photo capture is processed and shown in the preview`() =
        runTest(testDispatcher) {
            val viewModel = createViewModel()
            advanceUntilIdle()
            val scanResult = result(value("de1", "3"))
            processor.results.addLast(scanResult)

            viewModel.onImageCaptured(mock())

            assertEquals(FormScanStep.Processing(null), viewModel.uiState.value.step)
            advanceUntilIdle()
            val state = viewModel.uiState.value
            assertEquals(FormScanStep.Preview(null), state.step)
            assertSame(scanResult.previewImage, state.singleScan?.previewImage)
            assertEquals(scanResult.values, state.singleScan?.values)
        }

    @Test
    fun `section capture returns to the list with that tile scanned`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val scanResult = result(value("de1", "5"))
            processor.results.addLast(scanResult)

            viewModel.onCaptureSectionClick(sectionA.uid)
            assertEquals(FormScanStep.Camera(sectionA.uid), viewModel.uiState.value.step)
            viewModel.onImageCaptured(mock())
            assertEquals(FormScanStep.Processing(sectionA.uid), viewModel.uiState.value.step)
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertEquals(FormScanStep.SectionList, state.step)
            val tileA = state.sections.first { it.section.uid == sectionA.uid }
            val tileB = state.sections.first { it.section.uid == sectionB.uid }
            assertEquals(scanResult.values, tileA.scan?.values)
            assertNull(tileB.scan)
        }

    @Test
    fun `section retake replaces the previous scan`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "1")))

            viewModel.onViewPhotoClick(sectionA.uid)
            assertEquals(FormScanStep.Preview(sectionA.uid), viewModel.uiState.value.step)
            viewModel.onRetakeClick()
            assertEquals(FormScanStep.Camera(sectionA.uid), viewModel.uiState.value.step)
            val retake = result(value("de1", "2"))
            processor.results.addLast(retake)
            viewModel.onImageCaptured(mock())
            advanceUntilIdle()

            val tileA =
                viewModel.uiState.value.sections
                    .first { it.section.uid == sectionA.uid }
            assertEquals(retake.values, tileA.scan?.values)
            assertSame(retake.previewImage, tileA.scan?.previewImage)
        }

    @Test
    fun `processor failure shows the scan failed step and try again reopens the camera`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            processor.failure = IllegalStateException("unreadable")

            viewModel.onCaptureSectionClick(sectionA.uid)
            viewModel.onImageCaptured(mock())
            advanceUntilIdle()

            assertEquals(FormScanStep.ScanFailed(sectionA.uid), viewModel.uiState.value.step)
            viewModel.onTryAgainClick()
            assertEquals(FormScanStep.Camera(sectionA.uid), viewModel.uiState.value.step)
        }

    @Test
    fun `missing configuration shows the scan failed step`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            configRepository.hasConfig = false

            viewModel.onCaptureSectionClick(sectionB.uid)
            viewModel.onImageCaptured(mock())
            advanceUntilIdle()

            assertEquals(FormScanStep.ScanFailed(sectionB.uid), viewModel.uiState.value.step)
        }

    @Test
    fun `a section scan keeps the bubbles to check and counts only values above zero`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val scanResult = result(value("de1", "3"), value("de2", "0"), value("de3", "12")).copy(uncertainMarkCount = 4)

            scanSection(viewModel, sectionA.uid, scanResult)

            val scan =
                assertNotNull(
                    viewModel.uiState.value.sections
                        .first { it.section.uid == sectionA.uid }
                        .scan,
                )
            assertEquals(4, scan.uncertainMarkCount)
            assertEquals(2, scan.readValueCount)
            assertEquals(3, scan.values.size)
        }

    @Test
    fun `a refused photo says why and try again reopens the camera for that section`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            processor.failure = SectionNotReadableException(RefusalReason.ORIENTATION_UNCLEAR)

            viewModel.onCaptureSectionClick(sectionB.uid)
            viewModel.onImageCaptured(mock())
            advanceUntilIdle()

            assertEquals(FormScanStep.ScanFailed(sectionB.uid, RefusalReason.ORIENTATION_UNCLEAR), viewModel.uiState.value.step)
            viewModel.onTryAgainClick()
            assertEquals(FormScanStep.Camera(sectionB.uid), viewModel.uiState.value.step)
        }

    @Test
    fun `camera permission denied shows the permission step`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()

            viewModel.onCaptureSectionClick(sectionA.uid)
            viewModel.onCameraPermissionDenied()

            assertEquals(FormScanStep.CameraPermissionDenied(sectionA.uid), viewModel.uiState.value.step)
            viewModel.onTryAgainClick()
            assertEquals(FormScanStep.Camera(sectionA.uid), viewModel.uiState.value.step)
        }

    @Test
    fun `can save only after at least one section is scanned`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            assertFalse(viewModel.uiState.value.canSave)

            scanSection(viewModel, sectionA.uid, result(value("de1", "1")))

            assertTrue(viewModel.uiState.value.canSave)
        }

    @Test
    fun `save merges the values of all scanned sections and releases the images`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val valueA = value("de1", "1")
            val valueB = value("de2", "2")
            scanSection(viewModel, sectionA.uid, result(valueA))
            scanSection(viewModel, sectionB.uid, result(valueB))

            viewModel.onSaveClick()
            assertTrue(viewModel.uiState.value.isSaving)
            advanceUntilIdle()

            assertEquals(listOf(parameters to listOf(valueA, valueB)), valuesRepository.savedRequests)
            val state = viewModel.uiState.value
            assertEquals(FormScanStep.Saved, state.step)
            assertFalse(state.isSaving)
            assertNull(state.singleScan)
            assertTrue(state.sections.all { it.scan == null })
        }

    @Test
    fun `save failure keeps the scans and reports the error`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "1")))
            valuesRepository.failure = IllegalStateException("db error")

            viewModel.onSaveClick()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertEquals(SaveError.Failed, state.saveError)
            assertFalse(state.isSaving)
            assertEquals(FormScanStep.SectionList, state.step)
            assertNotNull(state.sections.first { it.section.uid == sectionA.uid }.scan)
        }

    @Test
    fun `values that would replace stored ones ask first and replace saves them`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val valueA = value("de1", "3")
            scanSection(viewModel, sectionA.uid, result(valueA))
            valuesRepository.changes = 2

            viewModel.onSaveClick()
            advanceUntilIdle()

            assertEquals(2, viewModel.uiState.value.replaceConfirmationCount)
            assertFalse(viewModel.uiState.value.canSave)
            assertTrue(valuesRepository.savedRequests.isEmpty())

            viewModel.onReplaceConfirmed()
            viewModel.onReplaceConfirmed()
            advanceUntilIdle()

            assertEquals(listOf(parameters to listOf(valueA)), valuesRepository.savedRequests)
            assertNull(viewModel.uiState.value.replaceConfirmationCount)
            assertEquals(FormScanStep.Saved, viewModel.uiState.value.step)
        }

    @Test
    fun `cancelling the replace confirmation saves nothing and keeps the scans`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "3")))
            valuesRepository.changes = 1
            viewModel.onSaveClick()
            advanceUntilIdle()

            viewModel.onBack()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertNull(state.replaceConfirmationCount)
            assertFalse(state.showDiscardConfirmation)
            assertTrue(valuesRepository.savedRequests.isEmpty())
            assertEquals(FormScanStep.SectionList, state.step)
            assertTrue(state.canSave)
        }

    @Test
    fun `saving twice while a save is running saves once`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "3")))

            viewModel.onSaveClick()
            viewModel.onSaveClick()
            advanceUntilIdle()

            assertEquals(1, valuesRepository.countRequests.size)
            assertEquals(1, valuesRepository.savedRequests.size)
        }

    @Test
    fun `values that could not be saved are reported and the scans stay`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "3"), value("de2", "4")))
            valuesRepository.failedCount = 1

            viewModel.onSaveClick()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertEquals(SaveError.ValuesNotSaved(1), state.saveError)
            assertEquals(FormScanStep.SectionList, state.step)
            assertNotNull(state.sections.first { it.section.uid == sectionA.uid }.scan)
            assertTrue(state.canSave)
        }

    @Test
    fun `a data set that became read only on save reports why`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            scanSection(viewModel, sectionA.uid, result(value("de1", "3")))
            valuesRepository.failure = DataSetNotEditableException(NotEditableReason.PERIOD_CLOSED)

            viewModel.onSaveClick()
            advanceUntilIdle()

            assertEquals(SaveError.NotEditable(NotEditableReason.PERIOD_CLOSED), viewModel.uiState.value.saveError)
        }

    @Test
    fun `a data set that cannot be edited says why before any photo and back exits`() =
        runTest(testDispatcher) {
            valuesRepository.notEditableReason = NotEditableReason.NO_WRITE_ACCESS
            sectionsRepository.sections = listOf(sectionA)
            val viewModel = createViewModel()
            val exits = collectExit(viewModel)
            advanceUntilIdle()

            assertEquals(FormScanStep.NotEditable(NotEditableReason.NO_WRITE_ACCESS), viewModel.uiState.value.step)

            viewModel.onBack()

            assertEquals(1, exits.size)
        }

    @Test
    fun `back from section camera or section preview returns to the list`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val exits = collectExit(viewModel)

            viewModel.onCaptureSectionClick(sectionA.uid)
            viewModel.onBack()
            assertEquals(FormScanStep.SectionList, viewModel.uiState.value.step)

            scanSection(viewModel, sectionA.uid, result(value("de1", "1")))
            viewModel.onViewPhotoClick(sectionA.uid)
            viewModel.onBack()
            advanceUntilIdle()

            assertEquals(FormScanStep.SectionList, viewModel.uiState.value.step)
            assertFalse(viewModel.uiState.value.showDiscardConfirmation)
            assertTrue(exits.isEmpty())
        }

    @Test
    fun `back on the list with scans asks to discard them`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val exits = collectExit(viewModel)
            scanSection(viewModel, sectionA.uid, result(value("de1", "1")))

            viewModel.onBack()
            assertTrue(viewModel.uiState.value.showDiscardConfirmation)
            viewModel.onDiscardDismissed()
            assertFalse(viewModel.uiState.value.showDiscardConfirmation)
            advanceUntilIdle()
            assertTrue(exits.isEmpty())

            viewModel.onBack()
            viewModel.onDiscardConfirmed()
            advanceUntilIdle()

            val state = viewModel.uiState.value
            assertFalse(state.showDiscardConfirmation)
            assertTrue(state.sections.all { it.scan == null })
            assertFalse(state.hasAnyScan)
            assertEquals(1, exits.size)
            assertTrue(valuesRepository.savedRequests.isEmpty())
            assertFalse(state.step == FormScanStep.Saved)
        }

    @Test
    fun `back on the list without scans exits`() =
        runTest(testDispatcher) {
            val viewModel = sectionViewModel()
            val exits = collectExit(viewModel)

            viewModel.onBack()
            advanceUntilIdle()

            assertEquals(1, exits.size)
            assertFalse(viewModel.uiState.value.showDiscardConfirmation)
        }
}
