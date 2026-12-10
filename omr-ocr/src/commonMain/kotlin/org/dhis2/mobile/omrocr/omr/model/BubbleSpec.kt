package org.dhis2.mobile.omrocr.omr.model

/**
 * One printed bubble design and the thresholds measured for it. Distances are in work pixels, where
 * one work pixel is 1/200 inch on paper.
 *
 * Bands around a bubble centre, by distance d:
 * - INNER (the mark): d <= [innerRadius]
 * - RING (the printed circle): [ringFrom] <= d < [ringUntil]
 * - OUTSIDE (just outside the circle): [outsideFrom] <= d < [outsideUntil]
 * - PAPER (paper around the bubble): [paperFrom] <= d <= [paperTo]
 *
 * A bubble is counted when its score is at most [shadedMax], and not sure when the score is between
 * [unsureLow] and [unsureHigh] or its printed ring was found [ringReach] pixels away. A photo with
 * more than [farShareMax] of its bubbles away from their printed ring is refused.
 *
 * Reuse a spec only for a form printed with the same bubble. For another bubble size, scale the
 * radii and [overlayRadius] by (new circle radius / 11.5) and measure the thresholds on real sheets.
 */
data class BubbleSpec(
    val innerRadius: Double,
    val ringFrom: Double,
    val ringUntil: Double,
    val outsideFrom: Double,
    val outsideUntil: Double,
    val paperFrom: Double,
    val paperTo: Double,
    val readStep: Int,
    val ringReach: Int,
    val shadedMax: Double,
    val unsureLow: Double,
    val unsureHigh: Double,
    val farShareMax: Double,
    val overlayRadius: Double,
) {
    companion object {
        /** Measured on 10 filled RI v2.1 sheets (60 tally photos). */
        val RI_V21 =
            BubbleSpec(
                innerRadius = 6.0,
                ringFrom = 10.5,
                ringUntil = 12.5,
                outsideFrom = 13.5,
                outsideUntil = 15.5,
                paperFrom = 13.5,
                paperTo = 16.0,
                readStep = 3,
                ringReach = 4,
                shadedMax = 0.75,
                unsureLow = 0.70,
                unsureHigh = 0.79,
                farShareMax = 0.20,
                overlayRadius = 13.0,
            )
    }
}
