package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.test.runTest
import org.dhis2.mobile.omrocr.domain.OmrTargetProblem
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.domain.omrIdStoreKey
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.OmrField
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.Cell
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class OmrFormConfigRepositoryImplTest {
    private val sectionX = paperSection("X", "X - Visits", "X | Visits | Boys", "X | Visits | Girls")
    private val sectionY = paperSection("Y", "Y - Referrals", "Y | Referrals")
    private val idSet =
        Dhis2IdSet(
            name = "Test form",
            dataSetUid = "formDataSet",
            targets =
                mapOf(
                    "X | Visits | Boys" to Dhis2Target("deVisitsAa1", "cocBoysAaa1"),
                    "X | Visits | Girls" to Dhis2Target("deVisitsAa1", "cocGirlsAa1"),
                    "Y | Referrals" to Dhis2Target("deReferral1", "cocDefault1"),
                ),
        )
    private val form = OmrForm(id = "test", name = "Test form", sections = listOf(sectionX, sectionY), idSets = listOf(idSet))
    private val repository = OmrFormConfigRepositoryImpl(forms = listOf(form))

    @Test
    fun `returns an empty layout for a data set that is not read from paper`() =
        runTest {
            assertEquals(
                OmrFormConfig(dataSetUid = "dataSet", sectionUid = "section", fields = emptyList()),
                repository.configFor("dataSet", "section"),
            )
        }

    @Test
    fun `returns an empty layout for a data set without sections`() =
        runTest {
            assertEquals(
                OmrFormConfig(dataSetUid = "dataSet", sectionUid = null, fields = emptyList()),
                repository.configFor("dataSet", null),
            )
        }

    @Test
    fun `a data set that is not read from paper keeps its own sections as tiles`() =
        runTest {
            assertNull(repository.scanPages("dataSet"))
        }

    @Test
    fun `a registered data set gets one tile per printed section`() =
        runTest {
            assertEquals(
                listOf(
                    FormSection(uid = "omr:X", displayName = "X - Visits"),
                    FormSection(uid = "omr:Y", displayName = "Y - Referrals"),
                ),
                repository.scanPages("formDataSet"),
            )
        }

    @Test
    fun `a printed section tile reads its section and saves to the ids of its id set`() =
        runTest {
            assertEquals(
                OmrFormConfig(
                    dataSetUid = "formDataSet",
                    sectionUid = "omr:X",
                    fields =
                        listOf(
                            OmrField(cellKey = "X | Visits | Boys", dataElementUid = "deVisitsAa1", categoryOptionComboUid = "cocBoysAaa1"),
                            OmrField(
                                cellKey = "X | Visits | Girls",
                                dataElementUid = "deVisitsAa1",
                                categoryOptionComboUid = "cocGirlsAa1",
                            ),
                        ),
                    paperSection = sectionX,
                ),
                repository.configFor("formDataSet", "omr:X"),
            )
        }

    @Test
    fun `a registered data set has no layout for a tile it does not print`() =
        runTest {
            assertNull(repository.configFor("formDataSet", "omr:Z"))
            assertNull(repository.configFor("formDataSet", "dhis2SectionUid"))
            assertNull(repository.configFor("formDataSet", null))
        }

    @Test
    fun `the registered forms give every RI section a layout with all its cells`() =
        runTest {
            val registered = OmrFormConfigRepositoryImpl()

            val pages = registered.scanPages("D8b6NdpAPFv").orEmpty()

            assertEquals(listOf("omr:B", "omr:C", "omr:D", "omr:E", "omr:F", "omr:G"), pages.map { it.uid })
            pages.forEach { page ->
                val config = registered.configFor("D8b6NdpAPFv", page.uid)
                assertEquals(config?.paperSection?.cells?.map { it.key }, config?.fields?.map { it.cellKey })
            }
        }

    @Test
    fun `ids from the data store replace the built-in ones when they cover every cell`() =
        runTest {
            val stored = storedRepository(entry(dataSet = "storeDataS1", boys = "cocStoreBo1"))

            assertEquals("storeDataS1", stored.idSetFor("storeDataS1")?.dataSetUid)
            assertEquals(
                "cocStoreBo1",
                stored
                    .configFor("storeDataS1", "omr:X")
                    ?.fields
                    ?.first()
                    ?.categoryOptionComboUid,
            )
        }

    @Test
    fun `a data store entry that misses a cell, has a bad uid or is not JSON falls back to the built-in ids`() =
        runTest {
            listOf(
                entry(dataSet = "storeDataS1").replace(""""Y | Referrals"""", """"Y | Other""""),
                entry(dataSet = "storeDataS1", boys = "not a uid"),
                "not json",
            ).forEach { broken ->
                val repository = storedRepository(broken)

                assertNull(repository.idSetFor("storeDataS1"))
                assertEquals(idSet, repository.idSetFor("formDataSet"))
            }
        }

    @Test
    fun `data store ids that fail the data set checks fall back to the built-in ids`() =
        runTest {
            val problem =
                OmrTargetProblem(
                    "X | Visits | Boys",
                    Dhis2Target("deStoreVis1", "cocStoreBo1"),
                    OmrTargetProblem.Reason.DATA_ELEMENT_NOT_IN_DATA_SET,
                )
            val repository = storedRepository(entry(dataSet = "storeDataS1"), checker(listOf(problem)))

            assertNull(repository.idSetFor("storeDataS1"))
            assertEquals(idSet, repository.idSetFor("formDataSet"))
        }

    private fun storedRepository(
        json: String,
        checker: OmrTargetsChecker = checker(emptyList()),
    ) = OmrFormConfigRepositoryImpl(forms = listOf(form), idStore = { key ->
        json.takeIf { key == omrIdStoreKey(form.id) }
    }, targetsChecker = checker)

    private fun checker(problems: List<OmrTargetProblem>) =
        object : OmrTargetsChecker {
            override suspend fun problems(idSet: Dhis2IdSet) = problems
        }

    private fun entry(
        dataSet: String,
        boys: String = "cocStoreBo1",
    ) = """
        {"dataSetUid": "$dataSet", "targets": {
          "X | Visits | Boys": {"dataElement": "deStoreVis1", "categoryOptionCombo": "$boys"},
          "X | Visits | Girls": {"dataElement": "deStoreVis1", "categoryOptionCombo": "cocStoreGi1"},
          "Y | Referrals": {"dataElement": "deStoreRef1", "categoryOptionCombo": "cocStoreDe1"}
        }}
        """.trimIndent()

    private fun paperSection(
        id: String,
        title: String,
        vararg keys: String,
    ) = PaperSection(
        id = id,
        title = title,
        bubbles = BubbleSpec.RI_V21,
        workWidth = 300,
        workHeight = 200,
        aspect = 1.5,
        columnGroups = listOf(listOf(0.1, 0.2), listOf(0.6, 0.7)),
        titleBox = FractionBox(left = 0.1, right = 0.3, top = 0.05, bottom = 0.1),
        cells = keys.mapIndexed { i, key -> Cell(key = key, rowsY = listOf(0.5), columnGroup = i % 2) },
    )
}
