package org.dhis2.mobile.omrocr.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.resources.Res
import org.dhis2.mobile.omrocr.resources.form_scan_cell_to_check
import org.dhis2.mobile.omrocr.resources.form_scan_processed_image
import org.dhis2.mobile.omrocr.resources.form_scan_retake_photo
import org.dhis2.mobile.omrocr.resources.form_scan_uncertain_marks
import org.dhis2.mobile.omrocr.resources.form_scan_values_read
import org.dhis2.mobile.omrocr.ui.state.CellCount
import org.dhis2.mobile.omrocr.ui.state.SaveError
import org.dhis2.mobile.omrocr.ui.state.SectionScan
import org.hisp.dhis.mobile.ui.designsystem.component.Button
import org.hisp.dhis.mobile.ui.designsystem.component.ButtonStyle
import org.hisp.dhis.mobile.ui.designsystem.theme.DHIS2Theme
import org.hisp.dhis.mobile.ui.designsystem.theme.Spacing
import org.hisp.dhis.mobile.ui.designsystem.theme.TextColor
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

const val UNCERTAIN_MARKS_TAG = "UNCERTAIN_MARKS"
const val CELL_COUNT_TAG = "CELL_COUNT"

@Composable
fun ScanPreviewContent(
    sectionUid: String?,
    scan: SectionScan,
    canSave: Boolean,
    isSaving: Boolean,
    saveError: SaveError?,
    onSaveClick: () -> Unit,
    onRetakeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isSingleScan = sectionUid == null

    Column(
        modifier = modifier.fillMaxSize().padding(Spacing.Spacing16),
        verticalArrangement = Arrangement.spacedBy(Spacing.Spacing16),
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.Spacing8),
        ) {
            item {
                Image(
                    bitmap = scan.previewImage,
                    contentDescription = stringResource(Res.string.form_scan_processed_image),
                    contentScale = ContentScale.Fit,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .aspectRatio(scan.previewImage.width.toFloat() / scan.previewImage.height),
                )
            }
            item {
                Text(
                    text = stringResource(Res.string.form_scan_values_read, scan.readValueCount),
                    style = MaterialTheme.typography.titleSmall,
                    color = TextColor.OnSurface,
                )
            }
            if (scan.uncertainMarkCount > 0) {
                item {
                    Text(
                        modifier = Modifier.testTag(UNCERTAIN_MARKS_TAG),
                        text =
                            pluralStringResource(
                                Res.plurals.form_scan_uncertain_marks,
                                scan.uncertainMarkCount,
                                scan.uncertainMarkCount,
                            ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextColor.OnWarningContainer,
                    )
                }
            }
            items(scan.cellCounts) { cellCount ->
                CellCountRow(cellCount)
            }
        }
        if (isSingleScan) {
            SaveValuesButton(
                enabled = canSave,
                onClick = onSaveClick,
            )
            saveError?.let { SaveErrorText(it) }
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            style = if (isSingleScan) ButtonStyle.OUTLINED else ButtonStyle.FILLED,
            enabled = !isSaving,
            text = stringResource(Res.string.form_scan_retake_photo),
            icon = { Icon(imageVector = Icons.Filled.PhotoCamera, contentDescription = null) },
            onClick = onRetakeClick,
        )
    }
}

@Composable
private fun CellCountRow(cellCount: CellCount) {
    val color =
        when {
            cellCount.toCheck -> TextColor.OnWarningContainer
            cellCount.isEmpty -> TextColor.OnSurfaceLight
            else -> TextColor.OnSurface
        }
    Row(
        modifier = Modifier.fillMaxWidth().testTag(CELL_COUNT_TAG),
        horizontalArrangement = Arrangement.spacedBy(Spacing.Spacing8),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = cellCount.label,
            style = MaterialTheme.typography.bodyMedium,
            color = color,
        )
        if (cellCount.toCheck) {
            Icon(
                modifier = Modifier.size(Spacing.Spacing16),
                imageVector = Icons.Outlined.WarningAmber,
                contentDescription = stringResource(Res.string.form_scan_cell_to_check),
                tint = color,
            )
        }
        Text(
            text = cellCount.count,
            style = MaterialTheme.typography.titleSmall,
            color = color,
        )
    }
}

@Preview
@Composable
private fun SingleScanPreviewContentPreview() {
    DHIS2Theme {
        ScanPreviewContent(
            sectionUid = null,
            scan = SectionScan(previewImage = ImageBitmap(300, 400), values = emptyList()),
            canSave = true,
            isSaving = false,
            saveError = null,
            onSaveClick = {},
            onRetakeClick = {},
        )
    }
}

@Preview
@Composable
private fun SectionScanPreviewContentPreview() {
    DHIS2Theme {
        ScanPreviewContent(
            sectionUid = "section",
            scan =
                SectionScan(
                    previewImage = ImageBitmap(300, 400),
                    values =
                        listOf(
                            ScannedDataValue("de1", "coc1", "3", cellKey = "C | BCG | Boys"),
                            ScannedDataValue("de1", "coc2", "1", cellKey = "C | BCG | Girls", toCheck = true),
                            ScannedDataValue("de2", "coc1", "0", cellKey = "C | OPV 0 | Boys"),
                        ),
                    uncertainMarkCount = 1,
                ),
            canSave = true,
            isSaving = false,
            saveError = null,
            onSaveClick = {},
            onRetakeClick = {},
        )
    }
}
