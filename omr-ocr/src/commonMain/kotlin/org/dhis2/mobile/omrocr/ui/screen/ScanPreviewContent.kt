package org.dhis2.mobile.omrocr.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.resources.Res
import org.dhis2.mobile.omrocr.resources.form_scan_cell_to_check
import org.dhis2.mobile.omrocr.resources.form_scan_processed_image
import org.dhis2.mobile.omrocr.resources.form_scan_retake_photo
import org.dhis2.mobile.omrocr.resources.form_scan_values_read
import org.dhis2.mobile.omrocr.resources.form_scan_values_to_check
import org.dhis2.mobile.omrocr.ui.state.CellCount
import org.dhis2.mobile.omrocr.ui.state.SaveError
import org.dhis2.mobile.omrocr.ui.state.SectionScan
import org.hisp.dhis.mobile.ui.designsystem.component.Button
import org.hisp.dhis.mobile.ui.designsystem.component.ButtonStyle
import org.hisp.dhis.mobile.ui.designsystem.theme.Border
import org.hisp.dhis.mobile.ui.designsystem.theme.DHIS2Theme
import org.hisp.dhis.mobile.ui.designsystem.theme.Outline
import org.hisp.dhis.mobile.ui.designsystem.theme.Radius
import org.hisp.dhis.mobile.ui.designsystem.theme.Spacing
import org.hisp.dhis.mobile.ui.designsystem.theme.SurfaceColor
import org.hisp.dhis.mobile.ui.designsystem.theme.TextColor
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

const val VALUES_TO_CHECK_TAG = "VALUES_TO_CHECK"
const val CELL_COUNT_TAG = "CELL_COUNT"

// The photo takes at most 60% of the space above the buttons; the list of counts starts right below it.
private const val PHOTO_MAX_SHARE = 0.6f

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
        BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxWidth()) {
            val photoMaxHeight = maxHeight * PHOTO_MAX_SHARE
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(Spacing.Spacing16),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(
                    bitmap = scan.previewImage,
                    contentDescription = stringResource(Res.string.form_scan_processed_image),
                    contentScale = ContentScale.Fit,
                    modifier =
                        Modifier
                            .heightIn(max = photoMaxHeight)
                            .aspectRatio(scan.previewImage.width.toFloat() / scan.previewImage.height),
                )
                CellCountList(
                    scan = scan,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                )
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

/** The counts read for each printed cell, scrolled on their own so the buttons stay in view. */
@Composable
private fun CellCountList(
    scan: SectionScan,
    modifier: Modifier = Modifier,
) {
    val cellCounts = scan.cellCounts
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(Spacing.Spacing8),
    ) {
        Text(
            text = stringResource(Res.string.form_scan_values_read, scan.valueCount),
            style = MaterialTheme.typography.titleSmall,
            color = TextColor.OnSurface,
        )
        if (scan.valuesToCheckCount > 0) {
            Text(
                modifier = Modifier.testTag(VALUES_TO_CHECK_TAG),
                text =
                    pluralStringResource(
                        Res.plurals.form_scan_values_to_check,
                        scan.valuesToCheckCount,
                        scan.valuesToCheckCount,
                    ),
                style = MaterialTheme.typography.bodySmall,
                color = TextColor.OnWarningContainer,
            )
        }
        LazyColumn(
            modifier =
                Modifier
                    .weight(1f, fill = false)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Radius.S))
                    .background(SurfaceColor.ContainerLow),
        ) {
            itemsIndexed(cellCounts) { index, cellCount ->
                if (index > 0) {
                    HorizontalDivider(thickness = Border.Thin, color = Outline.Light)
                }
                CellCountRow(cellCount)
            }
        }
    }
}

@Composable
private fun CellCountRow(cellCount: CellCount) {
    val color = if (cellCount.toCheck) TextColor.OnWarningContainer else TextColor.OnSurface
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .testTag(CELL_COUNT_TAG)
                .padding(horizontal = Spacing.Spacing12, vertical = Spacing.Spacing8),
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
                tint = SurfaceColor.Warning,
            )
        }
        Text(
            text = cellCount.count,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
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
                ),
            canSave = true,
            isSaving = false,
            saveError = null,
            onSaveClick = {},
            onRetakeClick = {},
        )
    }
}
