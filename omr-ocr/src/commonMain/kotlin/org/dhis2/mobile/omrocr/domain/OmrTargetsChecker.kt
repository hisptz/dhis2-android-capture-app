package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/** Checks a form's DHIS2 ids against the data set's metadata on this device before anything is read. */
interface OmrTargetsChecker {
    suspend fun problems(idSet: Dhis2IdSet): List<OmrTargetProblem>
}

data class OmrTargetProblem(
    val cellKey: String,
    val target: Dhis2Target,
    val reason: Reason,
) {
    enum class Reason {
        DATA_ELEMENT_NOT_IN_DATA_SET,
        CATEGORY_OPTION_COMBO_NOT_IN_CATEGORY_COMBO,
        VALUE_TYPE_NOT_NUMERIC,
        GREYED_FIELD,
    }
}

/** What the device knows about the data elements of a data set, keyed by data element uid. */
data class DataSetTargetsMetadata(
    val dataElements: Map<String, DataElementTargetMetadata>,
    val greyedFields: Set<Dhis2Target>,
)

data class DataElementTargetMetadata(
    val categoryOptionComboUids: Set<String>,
    val isNumeric: Boolean,
)

/** Thrown when a form's ids don't fit the data set on this device, so none of its tiles may be used. */
class ScanSetupException(
    val problems: List<OmrTargetProblem>,
    cause: Throwable? = null,
) : Exception("The scan setup does not match the data set: ${problems.size} problems", cause)

fun findTargetProblems(
    idSet: Dhis2IdSet,
    metadata: DataSetTargetsMetadata,
): List<OmrTargetProblem> =
    idSet.targets.flatMap { (key, target) ->
        val dataElement =
            metadata.dataElements[target.dataElementUid]
                ?: return@flatMap listOf(OmrTargetProblem(key, target, OmrTargetProblem.Reason.DATA_ELEMENT_NOT_IN_DATA_SET))
        listOfNotNull(
            OmrTargetProblem.Reason.CATEGORY_OPTION_COMBO_NOT_IN_CATEGORY_COMBO.takeUnless {
                target.categoryOptionComboUid in dataElement.categoryOptionComboUids
            },
            OmrTargetProblem.Reason.VALUE_TYPE_NOT_NUMERIC.takeUnless { dataElement.isNumeric },
            OmrTargetProblem.Reason.GREYED_FIELD.takeIf { target in metadata.greyedFields },
        ).map { OmrTargetProblem(key, target, it) }
    }
