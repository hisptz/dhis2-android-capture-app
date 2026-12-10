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
    val uncertainMarkCount: Int = 0,
) {
    /** Values read from the photo, not counting empty cells. */
    val readValueCount: Int get() = values.count { (it.value.toDoubleOrNull() ?: 0.0) > 0.0 }
}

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
