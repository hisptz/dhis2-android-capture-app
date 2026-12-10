package org.dhis2.mobile.omrocr.data

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.createBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import org.dhis2.mobile.omrocr.domain.FormImageProcessor
import org.dhis2.mobile.omrocr.model.FormScanResult
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.SectionRead
import org.opencv.android.Utils
import org.opencv.core.Core
import org.opencv.core.Mat
import org.opencv.core.Size
import org.opencv.imgproc.Imgproc
import kotlin.math.max
import kotlin.math.roundToInt

private const val PREVIEW_MAX_SIDE_PX = 1280
private const val FLIP_BOTH_AXES = -1

/**
 * Reads the values of one photographed section. [process] receives the section crop; when its
 * config has a paper section, every printed cell is read, zeros included, and the preview shows a
 * ring on each counted or doubtful bubble. Without one, only the preview is made.
 */
class OpenCvFormImageProcessor : FormImageProcessor {
    override suspend fun process(
        image: ImageBitmap,
        config: OmrFormConfig,
    ): FormScanResult =
        withContext(Dispatchers.Default) {
            check(OpenCv.isLoaded) { "OpenCV native library could not be loaded" }

            val source = Mat()
            val gray = Mat()
            val preview = Mat()
            try {
                Utils.bitmapToMat(image.asAndroidBitmap(), source)
                Imgproc.cvtColor(source, gray, Imgproc.COLOR_RGBA2GRAY)
                source.release()

                val section = config.paperSection
                if (section == null) {
                    gray.scaledForPreview(preview)
                    return@withContext FormScanResult(previewImage = preview.toImageBitmap(), values = emptyList())
                }

                val read = OpenCvTallySectionReader.read(gray, section)
                ensureActive()
                if (read.upsideDown) Core.flip(gray, gray, FLIP_BOTH_AXES)
                gray.scaledForPreview(preview)
                FormScanResult(
                    previewImage = preview.withReview(read, section),
                    values = read.toValues(config),
                    uncertainMarkCount = read.uncertainMarkCount,
                )
            } finally {
                source.release()
                gray.release()
                preview.release()
            }
        }

    private fun SectionRead.toValues(config: OmrFormConfig): List<ScannedDataValue> {
        val fields = config.fields.associateBy { it.cellKey }
        return cells.map { cellRead ->
            val field = checkNotNull(fields[cellRead.cell.key]) { "No DHIS2 ids for printed cell '${cellRead.cell.key}'" }
            ScannedDataValue(
                dataElementUid = field.dataElementUid,
                categoryOptionComboUid = field.categoryOptionComboUid,
                value = cellRead.count.toString(),
                cellKey = field.cellKey,
                toCheck = cellRead.toCheck,
            )
        }
    }

    private fun Mat.withReview(
        read: SectionRead,
        section: PaperSection,
    ): ImageBitmap {
        val rgba = Mat()
        try {
            Imgproc.cvtColor(this, rgba, Imgproc.COLOR_GRAY2RGBA)
            ReviewOverlay.draw(rgba, read, section)
            return rgba.toImageBitmap()
        } finally {
            rgba.release()
        }
    }

    private fun Mat.scaledForPreview(preview: Mat) {
        val longestSide = max(cols(), rows())
        if (longestSide > PREVIEW_MAX_SIDE_PX) {
            val scale = PREVIEW_MAX_SIDE_PX.toDouble() / longestSide
            Imgproc.resize(
                this,
                preview,
                Size((cols() * scale).roundToInt().toDouble(), (rows() * scale).roundToInt().toDouble()),
                0.0,
                0.0,
                Imgproc.INTER_AREA,
            )
        } else {
            copyTo(preview)
        }
    }

    private fun Mat.toImageBitmap(): ImageBitmap {
        val bitmap = createBitmap(cols(), rows())
        Utils.matToBitmap(this, bitmap)
        return bitmap.asImageBitmap()
    }
}
