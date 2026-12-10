package org.dhis2.mobile.omrocr.model

/** A value read from paper; [toCheck] when one of its counted bubbles was uncertain. */
data class ScannedDataValue(
    val dataElementUid: String,
    val categoryOptionComboUid: String,
    val value: String,
    val cellKey: String? = null,
    val toCheck: Boolean = false,
)
