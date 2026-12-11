package org.dhis2.mobile.omrocr.ui.contracts

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.compose.ui.geometry.Rect
import org.dhis2.mobile.omrocr.data.OpenCvCornerMarkerDetector
import org.dhis2.mobile.omrocr.data.toCandidate
import org.dhis2.mobile.omrocr.ui.camera.AutoCaptureState
import org.dhis2.mobile.omrocr.ui.camera.AutoCaptureTracker
import org.dhis2.mobile.omrocr.ui.camera.SectionCorners
import org.dhis2.mobile.omrocr.ui.camera.findSectionMarkers
import org.opencv.core.CvType
import org.opencv.core.Mat
import org.opencv.core.Size
import org.opencv.imgproc.Imgproc
import java.util.concurrent.TimeUnit

internal class CornerMarkerAnalyzer(
    private val isAvailable: () -> Boolean,
    private val guide: () -> Rect?,
    private val onFrameAspect: (Float) -> Unit,
    private val onStateChanged: (AutoCaptureState) -> Unit,
) : ImageAnalysis.Analyzer {
    private val tracker = AutoCaptureTracker()

    override fun analyze(image: ImageProxy) {
        image.use {
            if (!isAvailable()) {
                onStateChanged(AutoCaptureState.Unavailable)
                return
            }
            val rotation = it.imageInfo.rotationDegrees
            val isSideways = rotation == 90 || rotation == 270
            val frameAspect =
                if (isSideways) it.height.toFloat() / it.width else it.width.toFloat() / it.height
            onFrameAspect(frameAspect)
            val area = guide() ?: return

            val timeMillis = TimeUnit.NANOSECONDS.toMillis(it.imageInfo.timestamp)
            onStateChanged(tracker.update(it.findSection(frameAspect, area), timeMillis))
        }
    }

    private fun ImageProxy.findSection(
        frameAspect: Float,
        area: Rect,
    ): SectionCorners? {
        val luminance = planes[0]
        val gray = Mat(height, width, CvType.CV_8UC1, luminance.buffer, luminance.rowStride.toLong())
        try {
            findSectionIn(gray, frameAspect, area)?.let { return it }
            // Worn markers are found at some sizes and not others, so a frame without a section gets two more tries.
            for (factor in RETRY_SCALES) {
                val scaled = Mat()
                try {
                    Imgproc.resize(gray, scaled, Size(width * factor, height * factor), 0.0, 0.0, Imgproc.INTER_LINEAR)
                    findSectionIn(scaled, frameAspect, area)?.let { return it }
                } finally {
                    scaled.release()
                }
            }
            return null
        } finally {
            gray.release()
        }
    }

    private fun ImageProxy.findSectionIn(
        gray: Mat,
        frameAspect: Float,
        area: Rect,
    ): SectionCorners? {
        val candidates =
            OpenCvCornerMarkerDetector
                .findMarkers(gray)
                .map { marker -> marker.toCandidate(gray.cols(), gray.rows(), imageInfo.rotationDegrees) }
        return findSectionMarkers(candidates, frameAspect, area)?.corners
    }

    private companion object {
        val RETRY_SCALES = listOf(0.85, 1.25)
    }
}
