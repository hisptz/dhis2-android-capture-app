package org.dhis2.mobile.omrocr.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import org.dhis2.mobile.omrocr.resources.Res
import org.dhis2.mobile.omrocr.resources.form_scan_cancel
import org.dhis2.mobile.omrocr.resources.form_scan_replace
import org.dhis2.mobile.omrocr.resources.form_scan_replace_description
import org.dhis2.mobile.omrocr.resources.form_scan_replace_title
import org.hisp.dhis.mobile.ui.designsystem.component.BottomSheetShell
import org.hisp.dhis.mobile.ui.designsystem.component.Button
import org.hisp.dhis.mobile.ui.designsystem.component.ButtonStyle
import org.hisp.dhis.mobile.ui.designsystem.component.ColorStyle
import org.hisp.dhis.mobile.ui.designsystem.component.state.BottomSheetShellUIState
import org.hisp.dhis.mobile.ui.designsystem.theme.DHIS2Theme
import org.hisp.dhis.mobile.ui.designsystem.theme.Spacing
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource

const val REPLACE_VALUES_BUTTON_TAG = "REPLACE_VALUES_BUTTON"

@Composable
fun ReplaceValuesBottomSheet(
    replacedCount: Int,
    onReplaceConfirmed: () -> Unit,
    onReplaceDismissed: () -> Unit,
) {
    BottomSheetShell(
        uiState =
            BottomSheetShellUIState(
                title = stringResource(Res.string.form_scan_replace_title),
                description = pluralStringResource(Res.plurals.form_scan_replace_description, replacedCount, replacedCount),
            ),
        content = null,
        buttonBlock = {
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.Spacing8)) {
                Button(
                    modifier = Modifier.fillMaxWidth().testTag(REPLACE_VALUES_BUTTON_TAG),
                    style = ButtonStyle.FILLED,
                    colorStyle = ColorStyle.WARNING,
                    text = stringResource(Res.string.form_scan_replace),
                    onClick = onReplaceConfirmed,
                )
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    style = ButtonStyle.OUTLINED,
                    text = stringResource(Res.string.form_scan_cancel),
                    onClick = onReplaceDismissed,
                )
            }
        },
        onDismiss = onReplaceDismissed,
    )
}

@Preview
@Composable
private fun ReplaceValuesBottomSheetPreview() {
    DHIS2Theme {
        ReplaceValuesBottomSheet(replacedCount = 3, onReplaceConfirmed = {}, onReplaceDismissed = {})
    }
}
