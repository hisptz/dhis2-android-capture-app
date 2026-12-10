package org.dhis2.mobile.omrocr.model

/**
 * What a save did: [savedCount] values written, [removedCount] stored values cleared because the
 * paper is empty there, and [failedCount] values that could not be saved.
 */
data class SaveScannedValuesSummary(
    val savedCount: Int,
    val removedCount: Int = 0,
    val failedCount: Int = 0,
)
