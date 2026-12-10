package org.dhis2.mobile.omrocr.model

/**
 * A value read from paper. [cellKey] names the printed cell it was read from. [toCheck] is true
 * when one of the cell's bubbles was not read with certainty (orange ring on the preview).
 */
data class ScannedDataValue(
    val dataElementUid: String,
    val categoryOptionComboUid: String,
    val value: String,
    val cellKey: String? = null,
    val toCheck: Boolean = false,
)
