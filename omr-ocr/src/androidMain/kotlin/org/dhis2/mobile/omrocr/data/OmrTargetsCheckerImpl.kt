package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.withContext
import org.dhis2.mobile.commons.coroutine.Dispatcher
import org.dhis2.mobile.omrocr.domain.DataElementTargetMetadata
import org.dhis2.mobile.omrocr.domain.DataSetTargetsMetadata
import org.dhis2.mobile.omrocr.domain.OmrTargetProblem
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.domain.findTargetProblems
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.hisp.dhis.android.core.D2
import timber.log.Timber

internal class OmrTargetsCheckerImpl(
    private val d2: D2,
    private val dispatcher: Dispatcher,
) : OmrTargetsChecker {
    override suspend fun problems(idSet: Dhis2IdSet): List<OmrTargetProblem> =
        withContext(dispatcher.io) {
            findTargetProblems(idSet, metadataFor(idSet)).onEach { problem ->
                Timber.w(
                    "OMR id set %s: '%s' (data element %s, category option combo %s): %s",
                    idSet.name,
                    problem.cellKey,
                    problem.target.dataElementUid,
                    problem.target.categoryOptionComboUid,
                    problem.reason,
                )
            }
        }

    private fun metadataFor(idSet: Dhis2IdSet): DataSetTargetsMetadata {
        val usedDataElements =
            idSet.targets.values
                .map { it.dataElementUid }
                .toSet()
        val dataSetElements =
            d2
                .dataSetModule()
                .dataSets()
                .withDataSetElements()
                .uid(idSet.dataSetUid)
                .blockingGet()
                ?.dataSetElements()
                .orEmpty()
                .filter { it.dataElement().uid() in usedDataElements }
        val dataElements =
            d2
                .dataElementModule()
                .dataElements()
                .byUid()
                .`in`(dataSetElements.map { it.dataElement().uid() })
                .blockingGet()
                .associateBy { it.uid() }

        val targetsMetadata =
            dataSetElements.mapNotNull { dataSetElement ->
                val dataElement = dataElements[dataSetElement.dataElement().uid()] ?: return@mapNotNull null
                val categoryComboUid = dataSetElement.categoryCombo()?.uid() ?: dataElement.categoryCombo().uid()
                dataElement.uid() to
                    DataElementTargetMetadata(
                        categoryOptionComboUids = categoryOptionCombosOf(categoryComboUid),
                        isNumeric = dataElement.valueType()?.isNumeric == true,
                    )
            }
        return DataSetTargetsMetadata(dataElements = targetsMetadata.toMap(), greyedFields = greyedFieldsOf(idSet.dataSetUid))
    }

    private fun categoryOptionCombosOf(categoryComboUid: String): Set<String> =
        d2
            .categoryModule()
            .categoryOptionCombos()
            .byCategoryComboUid()
            .eq(categoryComboUid)
            .blockingGetUids()
            .toSet()

    private fun greyedFieldsOf(dataSetUid: String): Set<Dhis2Target> =
        d2
            .dataSetModule()
            .sections()
            .withGreyedFields()
            .byDataSetUid()
            .eq(dataSetUid)
            .blockingGet()
            .flatMap { it.greyedFields().orEmpty() }
            .mapNotNull { operand ->
                val dataElementUid = operand.dataElement()?.uid() ?: return@mapNotNull null
                val categoryOptionComboUid = operand.categoryOptionCombo()?.uid() ?: return@mapNotNull null
                Dhis2Target(dataElementUid = dataElementUid, categoryOptionComboUid = categoryOptionComboUid)
            }.toSet()
}
