package org.dhis2.mobile.omrocr.model

/** A value read from paper. [cellKey] names the printed cell it was read from, for logs. */
data class ScannedDataValue(
    val dataElementUid: String,
    val categoryOptionComboUid: String,
    val value: String,
    val cellKey: String? = null,
)
