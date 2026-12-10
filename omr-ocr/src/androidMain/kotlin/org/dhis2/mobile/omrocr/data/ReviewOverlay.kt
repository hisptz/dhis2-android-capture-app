package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.SectionRead
import org.opencv.core.Mat
import org.opencv.core.Point
import org.opencv.core.Scalar
import org.opencv.imgproc.Imgproc
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Rings drawn on the processed photo so the user can see what was read. Every ringed bubble is
 * counted: green when the reader is sure, orange when the user should check it. A bubble without a
 * ring is not counted.
 */
internal object ReviewOverlay {
    // The preview is RGBA, so colours are (red, green, blue, alpha).
    private val GREEN = Scalar(0.0, 170.0, 0.0, 255.0)
    private val ORANGE = Scalar(255.0, 140.0, 0.0, 255.0)
    private const val MIN_THICKNESS = 2
    private const val THICKNESS_DIVISOR = 7

    /** Draws the rings of [read] on [previewRgba], the upright crop scaled for display. */
    fun draw(
        previewRgba: Mat,
        read: SectionRead,
        section: PaperSection,
    ) {
        val width = previewRgba.cols()
        val height = previewRgba.rows()
        val radius = (section.bubbles.overlayRadius * width / section.workWidth).roundToInt()
        val thickness = max(MIN_THICKNESS, radius / THICKNESS_DIVISOR)
        read.bubbles.forEach { bubble ->
            if (bubble.counted) {
                val colour = if (bubble.toCheck) ORANGE else GREEN
                Imgproc.circle(previewRgba, Point(bubble.fx * width, bubble.fy * height), radius, colour, thickness, Imgproc.LINE_AA)
            }
        }
    }
}
