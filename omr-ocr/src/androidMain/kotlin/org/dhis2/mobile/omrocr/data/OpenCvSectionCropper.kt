package org.dhis2.mobile.omrocr.data

import android.graphics.Bitmap
import androidx.compose.ui.geometry.Rect
import androidx.core.graphics.createBitmap
import org.dhis2.mobile.omrocr.ui.camera.FULL_FRAME
import org.dhis2.mobile.omrocr.ui.camera.MarkerCandidate
import org.dhis2.mobile.omrocr.ui.camera.SectionCorners
import org.dhis2.mobile.omrocr.ui.camera.findSectionMarkers
import org.dhis2.mobile.omrocr.ui.camera.rectangleAspect
import org.opencv.android.Utils
import org.opencv.core.Core
import org.opencv.core.Mat
import org.opencv.core.MatOfPoint2f
import org.opencv.core.Point
import org.opencv.core.Size
import org.opencv.imgproc.Imgproc
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sqrt

internal object OpenCvSectionCropper {
    fun crop(
        photo: Bitmap,
        expected: SectionCorners?,
        area: Rect = FULL_FRAME,
    ): Bitmap? {
        if (!OpenCv.isLoaded) return null
        val rgba = Mat()
        val gray = Mat()
        var section: Mat? = null
        try {
            Utils.bitmapToMat(photo, rgba)
            Imgproc.cvtColor(rgba, gray, Imgproc.COLOR_RGBA2GRAY)
            section = crop(gray, expected, area) ?: return null
            return createBitmap(section.cols(), section.rows()).also { Utils.matToBitmap(section, it) }
        } finally {
            rgba.release()
            gray.release()
            section?.release()
        }
    }

    fun crop(
        gray: Mat,
        expected: SectionCorners? = null,
        area: Rect = FULL_FRAME,
    ): Mat? {
        val markers = OpenCvCornerMarkerDetector.findMarkers(gray)
        val candidates = markers.map { it.toCandidate(gray.cols(), gray.rows()) }
        val section =
            findSectionMarkers(
                candidates = candidates,
                frameAspect = gray.cols().toFloat() / gray.rows(),
                area = area,
                expected = expected,
            ) ?: return null

        fun MarkerCandidate.marker() = markers[candidates.indexOfFirst { it === this }]
        val chosen = section.all.map { it.marker() }
        val middle = Point(chosen.sumOf { it.center.x } / chosen.size, chosen.sumOf { it.center.y } / chosen.size)
        val centres = chosen.map { it.center }
        val (topLeft, topRight, bottomRight, bottomLeft) = centres

        val sideWidth = (distance(topLeft, topRight) + distance(bottomLeft, bottomRight)) / 2
        val sideHeight = (distance(topLeft, bottomLeft) + distance(topRight, bottomRight)) / 2
        if (sideWidth <= 0 || sideHeight <= 0) return null
        val aspect =
            rectangleAspect(topLeft.pair(), topRight.pair(), bottomRight.pair(), bottomLeft.pair(), gray.cols(), gray.rows())
                ?: (sideWidth / sideHeight)
        val centresWidth = sqrt(sideWidth * sideHeight * aspect)
        val centresHeight = sqrt(sideWidth * sideHeight / aspect)

        // Centres stay exact on a tilted page; each square's outer corner is a guess, so the margin is their average.
        val (marginX, marginY) =
            rectified(centres, centresWidth, centresHeight, chosen.map { it.outerCorner(middle) }).let { outer ->
                val (outerTopLeft, outerTopRight, outerBottomRight, outerBottomLeft) = outer
                val x = (-outerTopLeft.x + outerTopRight.x - centresWidth + outerBottomRight.x - centresWidth - outerBottomLeft.x) / 4
                val y = (-outerTopLeft.y - outerTopRight.y + outerBottomRight.y - centresHeight + outerBottomLeft.y - centresHeight) / 4
                x.coerceAtLeast(0.0) to y.coerceAtLeast(0.0)
            }
        val width = (centresWidth + 2 * marginX).roundToInt()
        val height = (centresHeight + 2 * marginY).roundToInt()

        val source = MatOfPoint2f(*centres.toTypedArray())
        val target =
            MatOfPoint2f(
                Point(marginX, marginY),
                Point(marginX + centresWidth, marginY),
                Point(marginX + centresWidth, marginY + centresHeight),
                Point(marginX, marginY + centresHeight),
            )
        val transform = Imgproc.getPerspectiveTransform(source, target)
        val cropped = Mat()
        try {
            Imgproc.warpPerspective(
                gray,
                cropped,
                transform,
                Size(width.toDouble(), height.toDouble()),
                Imgproc.INTER_LINEAR,
                Core.BORDER_REPLICATE,
            )
        } finally {
            source.release()
            target.release()
            transform.release()
        }
        return cropped
    }

    /** [points] in the rectangle that [centres] become when straightened to [width] x [height]. */
    private fun rectified(
        centres: List<Point>,
        width: Double,
        height: Double,
        points: List<Point>,
    ): List<Point> {
        val source = MatOfPoint2f(*centres.toTypedArray())
        val target = MatOfPoint2f(Point(0.0, 0.0), Point(width, 0.0), Point(width, height), Point(0.0, height))
        val transform = Imgproc.getPerspectiveTransform(source, target)
        val photo = MatOfPoint2f(*points.toTypedArray())
        val straight = MatOfPoint2f()
        try {
            Core.perspectiveTransform(photo, straight, transform)
            return straight.toList()
        } finally {
            source.release()
            target.release()
            transform.release()
            photo.release()
            straight.release()
        }
    }

    private fun Point.pair() = x to y

    private fun DetectedMarker.outerCorner(sectionMiddle: Point): Point = corners.maxBy { distance(it, sectionMiddle) }

    private fun distance(
        a: Point,
        b: Point,
    ) = hypot(a.x - b.x, a.y - b.y)
}
