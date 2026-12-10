package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Counts the shaded bubbles of one tally section, for any form. Every form-specific number comes from
 * the [PaperSection] and its [BubbleSpec].
 *
 * A bubble's score is its median ink divided by the bright paper just around it, so light, shadow
 * and pen colour don't matter. The printed ring of each bubble is also looked for around its layout
 * position: a ring found far away means the crop is off there.
 *
 * Keeps sample buffers: create one per photo and don't share it between threads.
 */
internal class TallyBubbleReader(
    private val spec: BubbleSpec,
) {
    private class Band(
        val dx: IntArray,
        val dy: IntArray,
    ) {
        val size: Int get() = dx.size
    }

    private val reach = ceil(max(spec.paperTo, spec.outsideUntil)).toInt()
    private val inner = band { it <= spec.innerRadius }
    private val paper = band { it >= spec.paperFrom && it <= spec.paperTo }
    private val ring = band { it >= spec.ringFrom && it < spec.ringUntil }
    private val outside = band { it >= spec.outsideFrom && it < spec.outsideUntil }
    private val readSearchDx = intArrayOf(0, spec.readStep, -spec.readStep, 0, 0)
    private val readSearchDy = intArrayOf(0, 0, 0, spec.readStep, -spec.readStep)
    private val innerBuffer = IntArray(inner.size)
    private val paperBuffer = IntArray(paper.size)

    internal val bandSizes: List<Int> get() = listOf(inner.size, paper.size, ring.size, outside.size)

    /** Refuses a crop whose shape doesn't match [section]: it is another section, or turned sideways. */
    fun checkShape(
        cropWidth: Int,
        cropHeight: Int,
        section: PaperSection,
    ) {
        val ratio = (cropWidth.toDouble() / cropHeight) / section.aspect
        if (abs(ratio - 1) > ASPECT_TOLERANCE) throw SectionNotReadableException(RefusalReason.WRONG_SHAPE)
    }

    /**
     * Reads [work], the crop resized to exactly the section's work size. Turns it upright first when
     * it was photographed upside down. Throws [SectionNotReadableException] when the photo can't be
     * read safely.
     */
    fun read(
        work: GrayImage,
        section: PaperSection,
    ): SectionRead {
        require(section.bubbles == spec) { "Reader built for another bubble spec" }
        require(work.width == section.workWidth && work.height == section.workHeight) { "Work image isn't the section's work size" }

        val upsideDown = isUpsideDown(work, section.titleBox)
        val image = if (upsideDown) work.rotated180() else work

        val bubbles = ArrayList<BubbleRead>(section.bubbleCount)
        var farCount = 0
        val cells =
            section.cells.map { cell ->
                var count = 0
                var cellToCheck = false
                for (fy in cell.rowsY) {
                    for (fx in section.columnGroups[cell.columnGroup]) {
                        val x = (fx * image.width).roundToInt()
                        val y = (fy * image.height).roundToInt()
                        val score = image.readScore(x, y)
                        val far = image.ringIsFar(x, y)
                        val counted = score <= spec.shadedMax
                        val unsure = (score > spec.unsureLow && score < spec.unsureHigh) || far
                        if (far) farCount++
                        if (counted) count++
                        val bubble = BubbleRead(fx = fx, fy = fy, score = score, counted = counted, unsure = unsure, far = far)
                        cellToCheck = cellToCheck || bubble.toCheck
                        bubbles += bubble
                    }
                }
                CellRead(cell = cell, count = count, toCheck = cellToCheck)
            }
        if (farCount.toDouble() / bubbles.size > spec.farShareMax) throw SectionNotReadableException(RefusalReason.NOT_ALIGNED)
        return SectionRead(cells = cells, bubbles = bubbles, upsideDown = upsideDown)
    }

    private fun isUpsideDown(
        work: GrayImage,
        titleBox: FractionBox,
    ): Boolean {
        val paperLevel = imagePercentile90(work)
        val diff = titleInk(work, titleBox, paperLevel, rotated = false) - titleInk(work, titleBox, paperLevel, rotated = true)
        return when {
            diff >= ORIENTATION_MARGIN -> false
            diff <= -ORIENTATION_MARGIN -> true
            else -> throw SectionNotReadableException(RefusalReason.ORIENTATION_UNCLEAR)
        }
    }

    /** Lowest median-ink-to-paper ratio of the centre and the four read-search spots; lower is darker. */
    private fun GrayImage.readScore(
        x: Int,
        y: Int,
    ): Double {
        var best = Double.POSITIVE_INFINITY
        for (i in readSearchDx.indices) {
            val cx = x + readSearchDx[i]
            val cy = y + readSearchDy[i]
            val paperLevel = percentile(sample(cx, cy, paper, paperBuffer), PAPER_PERCENTILE)
            if (paperLevel <= 0.0) continue
            val ink = sample(cx, cy, inner, innerBuffer)
            ink.sort()
            best = minOf(best, ink[ink.size / 2] / paperLevel)
        }
        return best
    }

    /** Whether the printed ring is strongest at the edge of the ring search, rather than near the layout position. */
    private fun GrayImage.ringIsFar(
        x: Int,
        y: Int,
    ): Boolean {
        var best = Double.NEGATIVE_INFINITY
        var bestDx = 0
        var bestDy = 0
        for (dy in -spec.ringReach..spec.ringReach) {
            for (dx in -spec.ringReach..spec.ringReach) {
                val cx = x + dx
                val cy = y + dy
                val paperLevel = percentile(sample(cx, cy, paper, paperBuffer), PAPER_PERCENTILE)
                if (paperLevel <= 0.0) continue
                val ringStrength = (mean(cx, cy, outside) - mean(cx, cy, ring)) / paperLevel
                if (ringStrength > best) {
                    best = ringStrength
                    bestDx = dx
                    bestDy = dy
                }
            }
        }
        return max(abs(bestDx), abs(bestDy)) == spec.ringReach
    }

    private fun GrayImage.sample(
        cx: Int,
        cy: Int,
        band: Band,
        out: IntArray,
    ): IntArray {
        for (i in 0 until band.size) out[i] = at(cx + band.dx[i], cy + band.dy[i])
        return out
    }

    private fun GrayImage.mean(
        cx: Int,
        cy: Int,
        band: Band,
    ): Double {
        var sum = 0L
        for (i in 0 until band.size) sum += at(cx + band.dx[i], cy + band.dy[i])
        return sum.toDouble() / band.size
    }

    private fun titleInk(
        work: GrayImage,
        box: FractionBox,
        paperLevel: Double,
        rotated: Boolean,
    ): Double {
        val x0 = (box.left * work.width).roundToInt().coerceIn(0, work.width)
        val x1 = (box.right * work.width).roundToInt().coerceIn(0, work.width)
        val y0 = (box.top * work.height).roundToInt().coerceIn(0, work.height)
        val y1 = (box.bottom * work.height).roundToInt().coerceIn(0, work.height)
        var dark = 0
        var total = 0
        for (y in y0 until y1) {
            for (x in x0 until x1) {
                val value = if (rotated) work.at(work.width - 1 - x, work.height - 1 - y) else work.at(x, y)
                total++
                if (value < TITLE_DARK * paperLevel) dark++
            }
        }
        return if (total == 0) 0.0 else dark.toDouble() / total
    }

    private fun band(keep: (Double) -> Boolean): Band {
        val dx = ArrayList<Int>()
        val dy = ArrayList<Int>()
        for (y in -reach..reach) {
            for (x in -reach..reach) {
                if (keep(hypot(x.toDouble(), y.toDouble()))) {
                    dx += x
                    dy += y
                }
            }
        }
        return Band(dx.toIntArray(), dy.toIntArray())
    }

    companion object {
        // Properties of the corner-marker crop and the printed title, the same for every form.
        private const val ASPECT_TOLERANCE = 0.06
        private const val ORIENTATION_MARGIN = 0.03
        private const val TITLE_DARK = 0.5
        private const val PAPER_PERCENTILE = 90.0
        private const val GRAY_LEVELS = 256

        /** NumPy-style linear percentile. Sorts [values] in place. */
        internal fun percentile(
            values: IntArray,
            p: Double,
        ): Double {
            values.sort()
            val position = p / 100.0 * (values.size - 1)
            val lo = floor(position).toInt()
            val hi = ceil(position).toInt()
            return values[lo] + (values[hi] - values[lo]) * (position - lo)
        }

        /** The 90th percentile of the whole image, as [percentile] gives it, from a histogram instead of a sort. */
        internal fun imagePercentile90(image: GrayImage): Double {
            val histogram = IntArray(GRAY_LEVELS)
            for (value in image.pixels) histogram[value]++
            val position = PAPER_PERCENTILE / 100.0 * (image.pixels.size - 1)
            val lo = floor(position).toInt()
            val hi = ceil(position).toInt()
            val a = valueAtRank(histogram, lo)
            val b = valueAtRank(histogram, hi)
            return a + (b - a) * (position - lo)
        }

        private fun valueAtRank(
            histogram: IntArray,
            rank: Int,
        ): Int {
            var seen = 0
            for (value in histogram.indices) {
                seen += histogram[value]
                if (seen > rank) return value
            }
            return histogram.size - 1
        }
    }
}
