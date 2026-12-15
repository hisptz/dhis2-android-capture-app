package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.dhis2.mobile.commons.coroutine.Dispatcher
import org.dhis2.mobile.omrocr.model.DataSetNotEditableException
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.SaveScannedValuesSummary
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.mockito.kotlin.mock
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ScannedValuesRepositoryImplTest {
    private val store = FakeDataValueStore()
    private val repository =
        ScannedValuesRepositoryImpl(
            store = store,
            domainErrorMapper = mock(),
            dispatcher = Dispatcher(io = Dispatchers.Unconfined, main = Dispatchers.Unconfined, default = Dispatchers.Unconfined),
        )
    private val parameters =
        FormScanParameters(
            dataSetUid = "dataSetUid1",
            dataSetName = "RI",
            organisationUnitUid = "orgUnitUid1",
            periodId = "202611",
            attributeOptionComboUid = "aocUid00001",
        )

    private fun scanned(
        dataElementUid: String,
        value: String,
    ) = ScannedDataValue(
        dataElementUid = dataElementUid,
        categoryOptionComboUid = "cocUid00001",
        value = value,
        cellKey = "B | $dataElementUid",
    )

    @Test
    fun `a count is written with its OMR comment`() =
        runTest {
            val summary = repository.saveValues(parameters, listOf(scanned("deCount0001", "3"))).getOrThrow()

            assertEquals(SaveScannedValuesSummary(savedCount = 1), summary)
            assertEquals("3" to "OMR: 3", store.values["deCount0001"])
        }

    @Test
    fun `a zero clears a stored value when zero is not significant, without a comment`() =
        runTest {
            store.values["deCount0001"] = "3" to "OMR: 3"

            val summary = repository.saveValues(parameters, listOf(scanned("deCount0001", "0"))).getOrThrow()

            assertEquals(SaveScannedValuesSummary(savedCount = 0, removedCount = 1), summary)
            assertNull(store.values["deCount0001"])
        }

    @Test
    fun `a zero on an empty cell changes nothing`() =
        runTest {
            val summary = repository.saveValues(parameters, listOf(scanned("deCount0001", "0"))).getOrThrow()

            assertEquals(SaveScannedValuesSummary(savedCount = 0), summary)
            assertTrue(store.deleted.isEmpty())
        }

    @Test
    fun `a zero is written when zero is significant`() =
        runTest {
            store.significantZeros += "deCount0001"
            store.values["deCount0001"] = "3" to null

            repository.saveValues(parameters, listOf(scanned("deCount0001", "0"))).getOrThrow()

            assertEquals("0" to "OMR: 0", store.values["deCount0001"])
        }

    @Test
    fun `a data set that cannot be edited saves nothing and says why`() =
        runTest {
            store.notEditableReason = NotEditableReason.PERIOD_CLOSED

            val failure = repository.saveValues(parameters, listOf(scanned("deCount0001", "3"))).exceptionOrNull()

            assertEquals(NotEditableReason.PERIOD_CLOSED, assertIs<DataSetNotEditableException>(failure).reason)
            assertTrue(store.values.isEmpty())
        }

    @Test
    fun `a value that fails is counted and the others are still saved`() =
        runTest {
            store.invalid += "deBroken001"

            val summary =
                repository.saveValues(parameters, listOf(scanned("deBroken001", "3"), scanned("deCount0001", "4"))).getOrThrow()

            assertEquals(SaveScannedValuesSummary(savedCount = 1, failedCount = 1), summary)
            assertEquals("4" to "OMR: 4", store.values["deCount0001"])
        }

    @Test
    fun `only stored values that the scan would change or clear are counted`() =
        runTest {
            store.values["deSame00001"] = "3" to null
            store.values["deChanged01"] = "5" to null
            store.values["deCleared01"] = "2" to null

            val changes =
                repository
                    .countChanges(
                        parameters,
                        listOf(
                            scanned("deSame00001", "3"),
                            scanned("deChanged01", "6"),
                            scanned("deCleared01", "0"),
                            scanned("deNew000001", "1"),
                            scanned("deEmpty0001", "0"),
                        ),
                    ).getOrThrow()

            assertEquals(2, changes)
        }

    private class FakeDataValueStore : DataValueStore {
        val values = mutableMapOf<String, Pair<String, String?>>()
        val deleted = mutableListOf<String>()
        val significantZeros = mutableSetOf<String>()
        val invalid = mutableSetOf<String>()
        var notEditableReason: NotEditableReason? = null

        override fun notEditableReason(parameters: FormScanParameters) = notEditableReason

        override fun zeroIsSignificant(dataElementUid: String) = dataElementUid in significantZeros

        override fun validate(
            dataElementUid: String,
            value: String,
        ): String {
            require(dataElementUid !in invalid) { "invalid" }
            return value
        }

        override fun storedValue(
            parameters: FormScanParameters,
            dataElementUid: String,
            categoryOptionComboUid: String,
        ) = values[dataElementUid]?.first

        override fun set(
            parameters: FormScanParameters,
            dataElementUid: String,
            categoryOptionComboUid: String,
            value: String,
            comment: String,
        ) {
            values[dataElementUid] = value to comment
        }

        override fun delete(
            parameters: FormScanParameters,
            dataElementUid: String,
            categoryOptionComboUid: String,
        ) {
            deleted += dataElementUid
            values.remove(dataElementUid)
        }
    }
}
