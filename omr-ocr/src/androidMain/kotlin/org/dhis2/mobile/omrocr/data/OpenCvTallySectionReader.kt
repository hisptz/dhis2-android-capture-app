package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.GrayImage
import org.dhis2.mobile.omrocr.omr.reader.SectionRead
import org.dhis2.mobile.omrocr.omr.reader.TallyBubbleReader
import org.opencv.core.CvType
import org.opencv.core.Mat
import org.opencv.core.Size
import org.opencv.imgproc.Imgproc

/** Feeds a section crop to the [TallyBubbleReader] at the section's work size. */
internal object OpenCvTallySectionReader {
    /** Reads [crop], a gray section crop; throws [SectionNotReadableException] when it can't be read safely. */
    fun read(
        crop: Mat,
        section: PaperSection,
    ): SectionRead {
        val reader = TallyBubbleReader(section.bubbles)
        reader.checkShape(crop.cols(), crop.rows(), section)
        return reader.read(workImage(crop, section), section)
    }

    /** [crop], the gray (CV_8UC1) section crop, resized to exactly the section's work size. */
    fun workImage(
        crop: Mat,
        section: PaperSection,
    ): GrayImage {
        require(crop.type() == CvType.CV_8UC1) { "The crop must be 8-bit gray" }
        val work = Mat()
        try {
            Imgproc.resize(
                crop,
                work,
                Size(section.workWidth.toDouble(), section.workHeight.toDouble()),
                0.0,
                0.0,
                Imgproc.INTER_AREA,
            )
            return work.toGrayImage()
        } finally {
            work.release()
        }
    }

    private fun Mat.toGrayImage(): GrayImage {
        val bytes = ByteArray(cols() * rows())
        get(0, 0, bytes)
        return GrayImage(cols(), rows(), IntArray(bytes.size) { bytes[it].toInt() and BYTE_MASK })
    }

    private const val BYTE_MASK = 0xFF
}
