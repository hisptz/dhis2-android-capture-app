package org.dhis2.mobile.omrocr.omr

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.runBlocking
import org.dhis2.mobile.omrocr.data.OmrFormConfigRepositoryImpl
import org.dhis2.mobile.omrocr.data.OpenCvFormImageProcessor
import org.dhis2.mobile.omrocr.data.OpenCvTallySectionReader
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.GrayImage
import org.dhis2.mobile.omrocr.omr.reader.SectionNotReadableException
import org.dhis2.mobile.omrocr.omr.reader.SectionRead
import org.dhis2.mobile.omrocr.omr.reader.TallyBubbleReader
import org.json.JSONObject
import org.opencv.android.Utils
import org.opencv.core.Mat
import org.opencv.imgproc.Imgproc
import kotlin.math.hypot
import kotlin.math.roundToInt

/**
 * Reads real crops and compares their values with the paper, also with white centres and faded ink.
 * [folder] holds gray PNG crops and `cases.json`: `{"cases": [{"file", "section", "values": {cellKey: count}}]}`.
 */
internal class GoldenCrops(
    private val form: OmrForm,
    private val folder: String,
) {
    data class Summary(
        val photos: Int,
        val refused: Int,
        val values: Int,
        val wrongValues: Int,
        val wrongWithWhiteCentres: Int,
        val wrongInPencil: Int,
        val orangeRings: Int,
        val photosWithOrange: Int,
        val problems: List<String>,
    )

    private val processor = OpenCvFormImageProcessor()
    private val configs = OmrFormConfigRepositoryImpl(forms = listOf(form))
    private val dataSetUid = form.idSets.first().dataSetUid
    private val pageUids =
        form.sections
            .map { it.id }
            .zip(checkNotNull(runBlocking { configs.scanPages(dataSetUid) }).map { it.uid })
            .toMap()

    fun read(): Summary =
        runBlocking {
            val cases = JSONObject(text("$folder/cases.json")).getJSONArray("cases")
            val problems = mutableListOf<String>()
            var refused = 0
            var values = 0
            var wrongValues = 0
            var wrongWithWhiteCentres = 0
            var wrongInPencil = 0
            val orangePerPhoto = mutableListOf<Int>()

            for (i in 0 until cases.length()) {
                val case = cases.getJSONObject(i)
                val file = case.getString("file")
                val config = checkNotNull(configs.configFor(dataSetUid, pageUids.getValue(case.getString("section"))))
                val section = checkNotNull(config.paperSection)
                val expected = case.getJSONObject("values").let { json -> json.keys().asSequence().associateWith { json.getString(it) } }
                val bitmap = bitmap("$folder/$file")
                try {
                    val result =
                        try {
                            processor.process(bitmap.asImageBitmap(), config)
                        } catch (e: SectionNotReadableException) {
                            refused++
                            problems += "$file refused: ${e.reason}"
                            continue
                        }
                    values += expected.size
                    wrongValues += problems.addWrong(file, "as photographed", result.values.associate { it.cellKey to it.value }, expected)
                    orangePerPhoto += result.uncertainMarkCount

                    val reader = TallyBubbleReader(section.bubbles)
                    val work = workImage(bitmap, section)
                    val first = reader.read(work, section)
                    val upright = if (first.upsideDown) work.rotated180() else work
                    val inkRadius = section.bubbles.inkRadius
                    val whiteCentres =
                        upright.changeCountedBubbles(first, section) { paper, value, d ->
                            if (d <=
                                WHITE_CENTRE
                            ) {
                                paper
                            } else {
                                value
                            }
                        }
                    val pencil =
                        upright.changeCountedBubbles(first, section) { paper, value, d ->
                            if (d <= inkRadius) (paper - PENCIL_FADE * (paper - value)).roundToInt() else value
                        }
                    wrongWithWhiteCentres +=
                        problems.addWrong(file, "with white centres", reader.read(whiteCentres, section).counts(), expected)
                    wrongInPencil += problems.addWrong(file, "in pencil", reader.read(pencil, section).counts(), expected)
                } finally {
                    bitmap.recycle()
                }
            }

            Summary(
                photos = cases.length(),
                refused = refused,
                values = values,
                wrongValues = wrongValues,
                wrongWithWhiteCentres = wrongWithWhiteCentres,
                wrongInPencil = wrongInPencil,
                orangeRings = orangePerPhoto.sum(),
                photosWithOrange = orangePerPhoto.count { it > 0 },
                problems = problems,
            ).also { Log.i(TAG, "${form.id}: $it") }
        }

    private fun MutableList<String>.addWrong(
        file: String,
        how: String,
        read: Map<String?, String>,
        expected: Map<String, String>,
    ): Int {
        val wrong = expected.filter { (key, value) -> read[key] != value }
        wrong.forEach { (key, value) -> this += "$file $how '$key': read ${read[key]}, paper says $value" }
        return wrong.size
    }

    private fun SectionRead.counts(): Map<String?, String> = cells.associate { it.cell.key to it.count.toString() }

    /** A copy with [change] applied to every pixel within the ink radius of each counted bubble of [read]. */
    private fun GrayImage.changeCountedBubbles(
        read: SectionRead,
        section: PaperSection,
        change: (paper: Int, value: Int, distance: Double) -> Int,
    ): GrayImage {
        val spec = section.bubbles
        val reach = spec.paperTo.toInt() + 1
        val changed = pixels.copyOf()
        read.bubbles.filter { it.counted }.forEach { bubble ->
            val cx = (bubble.fx * width).roundToInt()
            val cy = (bubble.fy * height).roundToInt()
            val around = mutableListOf<Int>()
            for (dy in -reach..reach) {
                for (dx in -reach..reach) {
                    if (hypot(dx.toDouble(), dy.toDouble()) in spec.paperFrom..spec.paperTo) around += at(cx + dx, cy + dy)
                }
            }
            val paper = TallyBubbleReader.percentile(around.toIntArray(), PAPER_PERCENTILE).roundToInt()
            for (dy in -reach..reach) {
                for (dx in -reach..reach) {
                    val x = cx + dx
                    val y = cy + dy
                    val d = hypot(dx.toDouble(), dy.toDouble())
                    if (x in 0 until width && y in 0 until height && d <= spec.inkRadius) {
                        changed[y * width + x] = change(paper, changed[y * width + x], d)
                    }
                }
            }
        }
        return GrayImage(width, height, changed)
    }

    private fun workImage(
        bitmap: Bitmap,
        section: PaperSection,
    ): GrayImage {
        val rgba = Mat()
        val gray = Mat()
        try {
            Utils.bitmapToMat(bitmap, rgba)
            Imgproc.cvtColor(rgba, gray, Imgproc.COLOR_RGBA2GRAY)
            return OpenCvTallySectionReader.workImage(gray, section)
        } finally {
            rgba.release()
            gray.release()
        }
    }

    private fun text(path: String): String = resource(path).bufferedReader().use { it.readText() }

    private fun bitmap(path: String): Bitmap =
        resource(path).use { stream ->
            checkNotNull(
                BitmapFactory.decodeStream(
                    stream,
                    null,
                    BitmapFactory.Options().apply {
                        inPreferredConfig =
                            Bitmap.Config.ARGB_8888
                    },
                ),
            )
        }

    private fun resource(path: String) = checkNotNull(javaClass.classLoader?.getResourceAsStream(path)) { "Missing test resource $path" }

    private companion object {
        const val TAG = "GoldenCrops"
        const val WHITE_CENTRE = 4.0
        const val PENCIL_FADE = 0.5
        const val PAPER_PERCENTILE = 90.0
    }
}
