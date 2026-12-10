package org.dhis2.mobile.omrocr.omr.model

/**
 * A printed bubble's bands (work px, 200 dpi) and thresholds. Score = share of the inside darker than
 * [inkCut] × the median paper around it, after a [blurSigma] blur; counted from [countedMin].
 */
data class BubbleSpec(
    val inkRadius: Double,
    val ringFrom: Double,
    val ringUntil: Double,
    val outsideFrom: Double,
    val outsideUntil: Double,
    val paperFrom: Double,
    val paperTo: Double,
    val ringReach: Int,
    val blurSigma: Double,
    val inkCut: Double,
    val countedMin: Double,
    val unsureLow: Double,
    val unsureHigh: Double,
    val farShareMax: Double,
    val overlayRadius: Double,
) {
    companion object {
        /** Measured on 63 RI photos: empty ≤ 0.12, ballpoint ≥ 0.57 (even hollow), half-faded ink ≥ 0.43 for 99%. */
        val RI_V21 =
            BubbleSpec(
                inkRadius = 9.0,
                ringFrom = 10.5,
                ringUntil = 12.5,
                outsideFrom = 13.5,
                outsideUntil = 15.5,
                paperFrom = 13.5,
                paperTo = 15.0,
                ringReach = 4,
                blurSigma = 1.0,
                inkCut = 0.85,
                countedMin = 0.20,
                unsureLow = 0.12,
                unsureHigh = 0.35,
                farShareMax = 0.20,
                overlayRadius = 13.0,
            )
    }
}
