package org.dhis2.mobile.omrocr.model

import androidx.compose.ui.graphics.ImageBitmap

/** [uncertainMarkCount] is the number of bubbles the user should check (orange rings on the preview). */
data class FormScanResult(
    val previewImage: ImageBitmap,
    val values: List<ScannedDataValue>,
    val uncertainMarkCount: Int = 0,
)
