package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.opencv.core.CvType
import org.opencv.core.Mat
import org.opencv.core.Point
import org.opencv.core.Scalar
import org.opencv.imgproc.Imgproc
import kotlin.math.roundToInt

/** A clean printed section as the cropper would return it, [SCALE] times its work size. */
internal object SyntheticCrop {
    const val SCALE = 2
    private const val RING_RADIUS = 11
    private const val RING_WIDTH = 2
    private const val FILL_RADIUS = 9
    private const val PAPER = 255.0
    private const val INK = 0.0
    private const val SHADE = 60.0

    /** Draws [section] with the first `shaded[cell index]` bubbles of each cell shaded. The caller releases it. */
    fun draw(
        section: PaperSection,
        shaded: Map<Int, Int> = emptyMap(),
    ): Mat {
        val width = section.workWidth * SCALE
        val height = section.workHeight * SCALE
        val crop = Mat(height, width, CvType.CV_8UC1, Scalar(PAPER))
        with(section.titleBox) {
            Imgproc.rectangle(crop, Point(left * width, top * height), Point(right * width, bottom * height), Scalar(INK), -1)
        }
        section.cells.forEachIndexed { index, cell ->
            val centres =
                cell.rowsY.indices.flatMap { row ->
                    section.columnGroups[cell.rowColumnGroups[row]].map { fx ->
                        Point((fx * width).roundToInt().toDouble(), (cell.rowsY[row] * height).roundToInt().toDouble())
                    }
                }
            centres.forEach { Imgproc.circle(crop, it, RING_RADIUS * SCALE, Scalar(INK), RING_WIDTH * SCALE) }
            centres.take(shaded[index] ?: 0).forEach { Imgproc.circle(crop, it, FILL_RADIUS * SCALE, Scalar(SHADE), -1) }
        }
        return crop
    }
}
