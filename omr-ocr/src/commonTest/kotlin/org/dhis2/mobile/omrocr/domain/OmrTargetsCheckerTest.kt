package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.omrocr.domain.OmrTargetProblem.Reason
import org.dhis2.mobile.omrocr.omr.forms.OmrForms
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class OmrTargetsCheckerTest {
    private val boys = Dhis2Target(dataElementUid = "deVisits001", categoryOptionComboUid = "cocBoys0001")
    private val girls = Dhis2Target(dataElementUid = "deVisits001", categoryOptionComboUid = "cocGirls001")
    private val idSet =
        Dhis2IdSet(name = "Test", dataSetUid = "dataSet0001", targets = mapOf("X | Boys" to boys, "X | Girls" to girls))
    private val fitting =
        DataSetTargetsMetadata(
            dataElements = mapOf("deVisits001" to DataElementTargetMetadata(setOf("cocBoys0001", "cocGirls001"), isNumeric = true)),
            greyedFields = emptySet(),
        )

    @Test
    fun `ids that fit the data set have no problems`() {
        assertTrue(findTargetProblems(idSet, fitting).isEmpty())
    }

    @Test
    fun `a category option combo outside its data element's category combo is reported with its key`() {
        val metadata =
            fitting.copy(dataElements = mapOf("deVisits001" to DataElementTargetMetadata(setOf("cocBoys0001"), isNumeric = true)))

        assertEquals(
            listOf(OmrTargetProblem("X | Girls", girls, Reason.CATEGORY_OPTION_COMBO_NOT_IN_CATEGORY_COMBO)),
            findTargetProblems(idSet, metadata),
        )
    }

    @Test
    fun `a data element that is not in the data set is reported for every key`() {
        assertEquals(
            listOf(
                OmrTargetProblem("X | Boys", boys, Reason.DATA_ELEMENT_NOT_IN_DATA_SET),
                OmrTargetProblem("X | Girls", girls, Reason.DATA_ELEMENT_NOT_IN_DATA_SET),
            ),
            findTargetProblems(idSet, fitting.copy(dataElements = emptyMap())),
        )
    }

    @Test
    fun `a data element that does not hold numbers is reported`() {
        val metadata =
            fitting.copy(
                dataElements =
                    mapOf("deVisits001" to DataElementTargetMetadata(setOf("cocBoys0001", "cocGirls001"), isNumeric = false)),
            )

        assertEquals(setOf(Reason.VALUE_TYPE_NOT_NUMERIC), findTargetProblems(idSet, metadata).map { it.reason }.toSet())
    }

    @Test
    fun `a greyed field is reported`() {
        assertEquals(
            listOf(OmrTargetProblem("X | Boys", boys, Reason.GREYED_FIELD)),
            findTargetProblems(idSet, fitting.copy(greyedFields = setOf(boys))),
        )
    }

    @Test
    fun `every registered id set fits metadata built from its own targets`() {
        OmrForms.ALL.flatMap { it.idSets }.forEach { set ->
            val metadata =
                DataSetTargetsMetadata(
                    dataElements =
                        set.targets.values
                            .groupBy({ it.dataElementUid }, { it.categoryOptionComboUid })
                            .mapValues { (_, cocs) -> DataElementTargetMetadata(cocs.toSet(), isNumeric = true) },
                    greyedFields = emptySet(),
                )
            assertTrue(findTargetProblems(set, metadata).isEmpty(), set.name)
        }
    }
}
