package org.dhis2.mobile.omrocr.domain

import kotlinx.coroutines.test.runTest
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.dhis2.mobile.omrocr.ui.viewmodel.FakeConfigRepository
import org.dhis2.mobile.omrocr.ui.viewmodel.FakeSectionsRepository
import org.dhis2.mobile.omrocr.ui.viewmodel.FakeTargetsChecker
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class GetFormSectionsTest {
    private val sectionsRepository = FakeSectionsRepository()
    private val configRepository = FakeConfigRepository()
    private val targetsChecker = FakeTargetsChecker()
    private val getFormSections =
        GetFormSections(
            repository = sectionsRepository,
            configRepository = configRepository,
            targetsChecker = targetsChecker,
        )

    private val dhis2Section = FormSection(uid = "dhis2Section", displayName = "Immunisation")
    private val printedSection = FormSection(uid = "omr:B", displayName = "B - Children vaccinated")
    private val idSet = Dhis2IdSet(name = "Form", dataSetUid = "dataSet", targets = emptyMap())
    private val problem =
        OmrTargetProblem("B | Row", Dhis2Target("de", "coc"), OmrTargetProblem.Reason.CATEGORY_OPTION_COMBO_NOT_IN_CATEGORY_COMBO)

    @Test
    fun `a data set read from paper shows its printed sections once its ids are checked`() =
        runTest {
            sectionsRepository.sections = listOf(dhis2Section)
            configRepository.pages = listOf(printedSection)
            configRepository.idSet = idSet

            assertEquals(listOf(printedSection), getFormSections("dataSet").getOrThrow())
            assertEquals(listOf(idSet), targetsChecker.checked)
        }

    @Test
    fun `any other data set shows its DHIS2 sections without a check`() =
        runTest {
            sectionsRepository.sections = listOf(dhis2Section)

            assertEquals(listOf(dhis2Section), getFormSections("dataSet").getOrThrow())
            assertTrue(targetsChecker.checked.isEmpty())
        }

    @Test
    fun `ids that do not fit the data set hide the printed sections`() =
        runTest {
            configRepository.pages = listOf(printedSection)
            configRepository.idSet = idSet
            targetsChecker.problems = listOf(problem)

            val failure = assertIs<ScanSetupException>(getFormSections("dataSet").exceptionOrNull())
            assertEquals(listOf(problem), failure.problems)
        }

    @Test
    fun `a check that cannot run hides the printed sections`() =
        runTest {
            configRepository.pages = listOf(printedSection)
            configRepository.idSet = idSet
            targetsChecker.failure = IllegalStateException("no metadata")

            assertIs<ScanSetupException>(getFormSections("dataSet").exceptionOrNull())
        }
}
