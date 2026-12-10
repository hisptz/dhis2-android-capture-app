package org.dhis2.mobile.omrocr.omr

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.ui.graphics.asImageBitmap
import kotlinx.coroutines.runBlocking
import org.dhis2.mobile.omrocr.data.HardCodedOmrFormConfigRepository
import org.dhis2.mobile.omrocr.data.OpenCvFormImageProcessor
import org.dhis2.mobile.omrocr.data.OpenCvTallySectionReader
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.BubbleRead
import org.dhis2.mobile.omrocr.omr.reader.SectionNotReadableException
import org.json.JSONObject
import org.opencv.android.Utils
import org.opencv.core.Mat
import org.opencv.imgproc.Imgproc

/**
 * Reads real section crops of a form with the app's processor and compares them with what is known
 * about each one: the values written on the paper, and the decision recorded for every bubble of the
 * same crop when the golden data was made.
 *
 * [folder] is a test resource folder with gray PNG crops (cut along the outer edges of the corner
 * markers, as the app's cropper does) and a `cases.json`:
 *
 * ```
 * { "cases": [ {
 *     "file": "sample-01-B.png",            // crop in [folder]
 *     "section": "B",                       // PaperSection id
 *     "values": { "<cell key>": "3", ... }, // what is written on the paper, for every cell
 *     "reference": {
 *       "status": "ok",
 *       "upsideDown": false,
 *       "orange": 0,                        // counted bubbles to check (orange rings)
 *       "bubbles": "GGG...",                // one decision per bubble, in the reader's order
 *       "matchesGroundTruth": true
 *     } } ] }
 * ```
 *
 * Bubble decisions: "." not counted, "G" counted, "O" counted but not sure (orange ring), "o" not
 * counted and not sure (no ring).
 */
internal class GoldenCrops(
    private val form: OmrForm,
    private val folder: String,
) {
    data class Summary(
        val photos: Int,
        val refused: Int,
        val wrongValues: Int,
        val values: Int,
        val orangeRings: Int,
        val photosWithOrange: Int,
        val maxOrangeInOnePhoto: Int,
        val referenceOrangeRings: Int,
        val bubbleMismatches: Int,
        val problems: List<String>,
    )

    private val processor = OpenCvFormImageProcessor()
    private val configs = HardCodedOmrFormConfigRepository(forms = listOf(form))
    private val dataSetUid = form.idSets.first().dataSetUid
    private val pageUids =
        form.sections
            .map { it.id }
            .zip(checkNotNull(configs.scanPages(dataSetUid)).map { it.uid })
            .toMap()

    fun read(): Summary =
        runBlocking {
            val cases = JSONObject(text("$folder/cases.json")).getJSONArray("cases")
            val problems = mutableListOf<String>()
            var refused = 0
            var wrongValues = 0
            var values = 0
            val orangePerPhoto = mutableListOf<Int>()
            var referenceOrange = 0
            var bubbleMismatches = 0

            for (i in 0 until cases.length()) {
                val case = cases.getJSONObject(i)
                val file = case.getString("file")
                val config = checkNotNull(configs.configFor(dataSetUid, pageUids.getValue(case.getString("section"))))
                val section = checkNotNull(config.paperSection)
                val reference = case.getJSONObject("reference")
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
                    val read = result.values.associate { it.cellKey to it.value }
                    values += expected.size
                    expected.filter { (key, value) -> read[key] != value }.forEach { (key, value) ->
                        wrongValues++
                        problems += "$file '$key': read ${read[key]}, paper says $value"
                    }
                    orangePerPhoto += result.uncertainMarkCount
                    if (result.uncertainMarkCount > 0 && result.values.none { it.toCheck }) {
                        problems += "$file: ${result.uncertainMarkCount} orange rings but no cell flagged to check"
                    }
                    referenceOrange += reference.optInt("orange")

                    val decisions = decisions(bitmap, section)
                    val referenceDecisions = reference.optString("bubbles")
                    val mismatches =
                        (0 until maxOf(decisions.length, referenceDecisions.length)).count {
                            decisions.getOrNull(it) !=
                                referenceDecisions.getOrNull(it)
                        }
                    if (mismatches > 0) {
                        bubbleMismatches += mismatches
                        problems +=
                            "$file: $mismatches bubbles differ from the recorded decisions\n  app: $decisions\n  ref: $referenceDecisions"
                    }
                } finally {
                    bitmap.recycle()
                }
            }

            Summary(
                photos = cases.length(),
                refused = refused,
                wrongValues = wrongValues,
                values = values,
                orangeRings = orangePerPhoto.sum(),
                photosWithOrange = orangePerPhoto.count { it > 0 },
                maxOrangeInOnePhoto = orangePerPhoto.maxOrNull() ?: 0,
                referenceOrangeRings = referenceOrange,
                bubbleMismatches = bubbleMismatches,
                problems = problems,
            ).also { Log.i(TAG, "${form.id}: $it") }
        }

    private fun decisions(
        bitmap: Bitmap,
        section: PaperSection,
    ): String {
        val rgba = Mat()
        val gray = Mat()
        try {
            Utils.bitmapToMat(bitmap, rgba)
            Imgproc.cvtColor(rgba, gray, Imgproc.COLOR_RGBA2GRAY)
            return OpenCvTallySectionReader
                .read(gray, section)
                .bubbles
                .joinToString("") { it.decision() }
        } finally {
            rgba.release()
            gray.release()
        }
    }

    private fun BubbleRead.decision(): String =
        when {
            counted && unsure -> "O"
            counted -> "G"
            unsure -> "o"
            else -> "."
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
    }
}
