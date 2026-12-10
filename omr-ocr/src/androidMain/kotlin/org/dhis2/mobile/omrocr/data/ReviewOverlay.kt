package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.SectionRead
import org.opencv.core.Mat
import org.opencv.core.Point
import org.opencv.core.Scalar
import org.opencv.core.Size
import org.opencv.imgproc.Imgproc
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Rings drawn on the processed photo so the user can see what was read: green on a counted bubble,
 * orange on a counted bubble to check, dashed orange on an uncounted bubble to check.
 */
internal object ReviewOverlay {
    // The preview is RGBA, so colours are (red, green, blue, alpha).
    private val GREEN = Scalar(0.0, 170.0, 0.0, 255.0)
    private val ORANGE = Scalar(255.0, 140.0, 0.0, 255.0)
    private const val DASH_COUNT = 12
    private const val DASH_STEP_DEGREES = 30.0
    private const val DASH_LENGTH_DEGREES = 18.0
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
        val axes = Size(radius.toDouble(), radius.toDouble())
        read.bubbles.forEach { bubble ->
            val centre = Point(bubble.fx * width, bubble.fy * height)
            when {
                bubble.unsure && bubble.counted ->
                    Imgproc.circle(previewRgba, centre, radius, ORANGE, thickness, Imgproc.LINE_AA)
                bubble.unsure ->
                    repeat(DASH_COUNT) { i ->
                        val start = i * DASH_STEP_DEGREES
                        Imgproc.ellipse(
                            previewRgba,
                            centre,
                            axes,
                            0.0,
                            start,
                            start + DASH_LENGTH_DEGREES,
                            ORANGE,
                            thickness,
                            Imgproc.LINE_AA,
                        )
                    }
                bubble.counted ->
                    Imgproc.circle(previewRgba, centre, radius, GREEN, thickness, Imgproc.LINE_AA)
            }
        }
    }
}
