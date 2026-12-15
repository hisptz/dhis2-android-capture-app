package org.dhis2.mobile.omrocr.ui.state

import androidx.compose.ui.graphics.ImageBitmap
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.omr.reader.RefusalReason

data class FormScanUiState(
    val dataSetName: String = "",
    val isLoadingSections: Boolean = true,
    val sections: List<SectionScanUiModel> = emptyList(),
    val singleScan: SectionScan? = null,
    val step: FormScanStep = FormScanStep.Loading,
    val isSaving: Boolean = false,
    val saveError: SaveError? = null,
    val showDiscardConfirmation: Boolean = false,
    val replaceConfirmationCount: Int? = null,
) {
    val hasSections: Boolean get() = sections.isNotEmpty()
    val hasAnyScan: Boolean get() = singleScan != null || sections.any { it.scan != null }
    val canSave: Boolean get() = hasAnyScan && !isSaving && replaceConfirmationCount == null
    val valuesToSave: List<ScannedDataValue>
        get() = singleScan?.values ?: sections.mapNotNull { it.scan }.flatMap { it.values }
}

data class SectionScanUiModel(
    val section: FormSection,
    val scan: SectionScan? = null,
)

data class SectionScan(
    val previewImage: ImageBitmap,
    val values: List<ScannedDataValue>,
) {
    /** Values read from the photo: one per printed cell, empty cells included, as listed under the photo. */
    val valueCount: Int get() = values.size

    /** Values with a bubble the reader was not sure of: shown in orange under the photo. */
    val valuesToCheckCount: Int get() = values.count { it.toCheck }

    /** One line per printed cell, in the order of the paper, for the user to compare with the photo. */
    val cellCounts: List<CellCount>
        get() =
            values.mapNotNull { value ->
                value.cellKey?.let { key ->
                    CellCount(label = key.cellLabel(), count = value.value, toCheck = value.toCheck)
                }
            }
}

/** A cell as the user reads it on the review screen: its printed row and column, and its count. */
data class CellCount(
    val label: String,
    val count: String,
    val toCheck: Boolean,
)

private const val CELL_KEY_SEPARATOR = " | "
private const val CELL_LABEL_SEPARATOR = " · "

/** `"C | BCG | Boys"` becomes `"BCG · Boys"`: the section is already named on the screen. */
private fun String.cellLabel(): String =
    split(CELL_KEY_SEPARATOR)
        .let { parts -> if (parts.size > 1) parts.drop(1) else parts }
        .joinToString(CELL_LABEL_SEPARATOR)

sealed interface SaveError {
    data object Failed : SaveError

    data class ValuesNotSaved(
        val count: Int,
    ) : SaveError

    data class NotEditable(
        val reason: NotEditableReason,
    ) : SaveError
}

sealed interface FormScanStep {
    data object Loading : FormScanStep

    data object ScanSetupMismatch : FormScanStep

    data class NotEditable(
        val reason: NotEditableReason,
    ) : FormScanStep

    data object SectionList : FormScanStep

    data class Camera(
        val sectionUid: String?,
    ) : FormScanStep

    data class Processing(
        val sectionUid: String?,
    ) : FormScanStep

    data class Preview(
        val sectionUid: String?,
    ) : FormScanStep

    data class ScanFailed(
        val sectionUid: String?,
        val reason: RefusalReason? = null,
    ) : FormScanStep

    data class CameraPermissionDenied(
        val sectionUid: String?,
    ) : FormScanStep

    data object Saved : FormScanStep
}
