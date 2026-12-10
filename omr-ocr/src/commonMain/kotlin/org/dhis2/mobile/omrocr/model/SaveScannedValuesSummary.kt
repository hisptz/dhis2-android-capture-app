package org.dhis2.mobile.omrocr.model

/** Values written, stored values cleared for empty cells, and values that failed. */
data class SaveScannedValuesSummary(
    val savedCount: Int,
    val removedCount: Int = 0,
    val failedCount: Int = 0,
)
