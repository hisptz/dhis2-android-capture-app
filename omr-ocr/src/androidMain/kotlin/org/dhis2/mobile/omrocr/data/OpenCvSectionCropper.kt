package org.dhis2.mobile.omrocr.data

import android.graphics.Bitmap
import androidx.compose.ui.geometry.Rect
import androidx.core.graphics.createBitmap
import org.dhis2.mobile.omrocr.ui.camera.FULL_FRAME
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
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sqrt

/** Long sides (px) of the smaller copies searched, in turn, when worn corner markers aren't found at full size. */
private val FALLBACK_LONG_SIDES = listOf(1600, 1300, 1100, 900, 800, 600)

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
        val chosen = findCorners(gray, expected, area) ?: return null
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

    /** The section's four markers in [gray]'s pixels; worn print breaks up at full size, so smaller copies are tried next. */
    private fun findCorners(
        gray: Mat,
        expected: SectionCorners?,
        area: Rect,
    ): List<DetectedMarker>? {
        findCornersAt(gray, expected, area)?.let { return it }
        val longSide = max(gray.cols(), gray.rows())
        for (side in FALLBACK_LONG_SIDES.filter { it < longSide }) {
            val factor = side.toDouble() / longSide
            val small = Mat()
            try {
                Imgproc.resize(gray, small, Size(gray.cols() * factor, gray.rows() * factor), 0.0, 0.0, Imgproc.INTER_AREA)
                findCornersAt(small, expected, area)?.let { found -> return found.map { it.scaledBy(1 / factor) } }
            } finally {
                small.release()
            }
        }
        return null
    }

    private fun findCornersAt(
        gray: Mat,
        expected: SectionCorners?,
        area: Rect,
    ): List<DetectedMarker>? {
        val markers = OpenCvCornerMarkerDetector.findMarkers(gray)
        val candidates = markers.map { it.toCandidate(gray.cols(), gray.rows()) }
        val section =
            findSectionMarkers(
                candidates = candidates,
                frameAspect = gray.cols().toFloat() / gray.rows(),
                area = area,
                expected = expected,
            ) ?: return null
        return section.all.map { chosen -> markers[candidates.indexOfFirst { it === chosen }] }
    }

    private fun DetectedMarker.scaledBy(factor: Double) =
        copy(center = Point(center.x * factor, center.y * factor), corners = corners.map { Point(it.x * factor, it.y * factor) })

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
