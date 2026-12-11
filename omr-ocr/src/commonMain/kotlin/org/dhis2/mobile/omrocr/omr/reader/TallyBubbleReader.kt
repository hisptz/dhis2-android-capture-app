package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.roundToInt

/** Counts the shaded bubbles of a section for any form; keeps buffers, so use one per photo and thread. */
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
    private val inside = band { it <= spec.inkRadius }
    private val paper = band { it >= spec.paperFrom && it <= spec.paperTo }
    private val ring = band { it >= spec.ringFrom && it < spec.ringUntil }
    private val outside = band { it >= spec.outsideFrom && it < spec.outsideUntil }
    private val paperBuffer = IntArray(paper.size)
    private val blurKernel = gaussianKernel(spec.blurSigma)
    private var ringX = 0
    private var ringY = 0
    private var ringContrast = 0.0

    internal val bandSizes: List<Int> get() = listOf(inside.size, paper.size, ring.size, outside.size)

    /** Refuses a crop whose shape doesn't match [section]: it is another section, or turned sideways. */
    fun checkShape(
        cropWidth: Int,
        cropHeight: Int,
        section: PaperSection,
    ) {
        val ratio = (cropWidth.toDouble() / cropHeight) / section.aspect
        if (abs(ratio - 1) > ASPECT_TOLERANCE) throw SectionNotReadableException(RefusalReason.WRONG_SHAPE)
    }

    /** Reads [work] at the section's work size, turning it upright if needed. */
    fun read(
        work: GrayImage,
        section: PaperSection,
    ): SectionRead {
        require(section.bubbles == spec) { "Reader built for another bubble spec" }
        require(work.width == section.workWidth && work.height == section.workHeight) { "Work image isn't the section's work size" }

        val upsideDown = ringsSayUpsideDown(work, section) ?: isUpsideDown(work, section.titleBox)
        val image = if (upsideDown) work.rotated180() else work
        val blurred = image.blurred()

        val bubbles = ArrayList<BubbleRead>(section.bubbleCount)
        var farCount = 0
        val cells =
            section.cells.map { cell ->
                var count = 0
                var cellToCheck = false
                for (row in cell.rowsY.indices) {
                    val fy = cell.rowsY[row]
                    for (fx in section.columnGroups[cell.rowColumnGroups[row]]) {
                        val far = image.findRing((fx * image.width).roundToInt(), (fy * image.height).roundToInt())
                        val score = image.inkCover(blurred, ringX, ringY)
                        val counted = score >= spec.countedMin
                        val unsure = score > spec.unsureLow && score < spec.unsureHigh
                        if (far) farCount++
                        if (counted) count++
                        val bubble =
                            BubbleRead(
                                fx = ringX.toDouble() / image.width,
                                fy = ringY.toDouble() / image.height,
                                score = score,
                                counted = counted,
                                unsure = unsure,
                                far = far,
                            )
                        cellToCheck = cellToCheck || bubble.toCheck
                        bubbles += bubble
                    }
                }
                CellRead(cell = cell, count = count, toCheck = cellToCheck)
            }
        if (farCount.toDouble() / bubbles.size > spec.farShareMax) throw SectionNotReadableException(RefusalReason.NOT_ALIGNED)
        return SectionRead(cells = cells, bubbles = bubbles, upsideDown = upsideDown)
    }

    /** Votes with the rings that have no partner when turned 180°: they line up only the right way up; null if too few or unclear. */
    private fun ringsSayUpsideDown(
        work: GrayImage,
        section: PaperSection,
    ): Boolean? {
        val lone = loneRings(section, work.width, work.height)
        val count = lone.size / 2
        if (count < MIN_LONE_RINGS) return null
        val upright = DoubleArray(count)
        val turned = DoubleArray(count)
        for (i in 0 until count) {
            val x = lone[2 * i]
            val y = lone[2 * i + 1]
            work.findRing(x, y)
            upright[i] = ringContrast
            work.findRing(work.width - 1 - x, work.height - 1 - y)
            turned[i] = ringContrast
        }
        upright.sort()
        turned.sort()
        val floor = RING_FLOOR * imagePercentile90(work)
        val up = upright[count / 2]
        val down = turned[count / 2]
        return when {
            up >= RING_RATIO * max(down, floor) -> false
            down >= RING_RATIO * max(up, floor) -> true
            else -> null
        }
    }

    /** Work positions (x, y pairs) of the bubbles with no bubble near their 180° turned place. */
    private fun loneRings(
        section: PaperSection,
        width: Int,
        height: Int,
    ): IntArray {
        val xs = IntArray(section.bubbleCount)
        val ys = IntArray(section.bubbleCount)
        var n = 0
        for (cell in section.cells) {
            for (row in cell.rowsY.indices) {
                for (fx in section.columnGroups[cell.rowColumnGroups[row]]) {
                    xs[n] = (fx * width).roundToInt()
                    ys[n] = (cell.rowsY[row] * height).roundToInt()
                    n++
                }
            }
        }
        val reach = LONE_DISTANCE * LONE_DISTANCE
        val lone = IntArray(2 * n)
        var count = 0
        for (i in 0 until n) {
            val tx = width - 1 - xs[i]
            val ty = height - 1 - ys[i]
            var paired = false
            for (j in 0 until n) {
                val dx = xs[j] - tx
                val dy = ys[j] - ty
                if (dx * dx + dy * dy <= reach) {
                    paired = true
                    break
                }
            }
            if (!paired) {
                lone[2 * count] = xs[i]
                lone[2 * count + 1] = ys[i]
                count++
            }
        }
        return lone.copyOf(2 * count)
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

    /** Finds the ring centre near ([x], [y]) into [ringX], [ringY], its strength into [ringContrast]; true when at the search edge. */
    private fun GrayImage.findRing(
        x: Int,
        y: Int,
    ): Boolean {
        var best = Double.NEGATIVE_INFINITY
        var bestDx = 0
        var bestDy = 0
        for (dy in -spec.ringReach..spec.ringReach) {
            for (dx in -spec.ringReach..spec.ringReach) {
                val ringStrength = mean(x + dx, y + dy, outside) - mean(x + dx, y + dy, ring)
                if (ringStrength > best) {
                    best = ringStrength
                    bestDx = dx
                    bestDy = dy
                }
            }
        }
        ringX = x + bestDx
        ringY = y + bestDy
        ringContrast = best
        return max(abs(bestDx), abs(bestDy)) == spec.ringReach
    }

    /** Share of the inside of the bubble at ([x], [y]) that is ink in [blurred]: darker than the cut below the paper around it. */
    private fun GrayImage.inkCover(
        blurred: FloatArray,
        x: Int,
        y: Int,
    ): Double {
        val paperLevel = percentile(sample(x, y, paper, paperBuffer), PAPER_MEDIAN)
        val cut = spec.inkCut * paperLevel
        var ink = 0
        for (i in 0 until inside.size) {
            val px = (x + inside.dx[i]).coerceIn(0, width - 1)
            val py = (y + inside.dy[i]).coerceIn(0, height - 1)
            if (blurred[py * width + px] < cut) ink++
        }
        return ink.toDouble() / inside.size
    }

    /** The image after a Gaussian blur with [blurKernel], rows then columns, edges repeated. */
    private fun GrayImage.blurred(): FloatArray {
        val radius = blurKernel.size / 2
        val rows = FloatArray(width * height)
        for (y in 0 until height) {
            for (x in 0 until width) {
                var sum = 0.0
                for (k in blurKernel.indices) sum += blurKernel[k] * at(x + k - radius, y)
                rows[y * width + x] = sum.toFloat()
            }
        }
        val out = FloatArray(width * height)
        for (y in 0 until height) {
            for (x in 0 until width) {
                var sum = 0.0
                for (k in blurKernel.indices) sum += blurKernel[k] * rows[(y + k - radius).coerceIn(0, height - 1) * width + x]
                out[y * width + x] = sum.toFloat()
            }
        }
        return out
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
        private const val ASPECT_TOLERANCE = 0.06
        private const val ORIENTATION_MARGIN = 0.03
        private const val MIN_LONE_RINGS = 20
        private const val LONE_DISTANCE = 8
        private const val RING_RATIO = 2.0
        private const val RING_FLOOR = 0.05
        private const val TITLE_DARK = 0.5
        private const val PAPER_PERCENTILE = 90.0
        private const val PAPER_MEDIAN = 50.0
        private const val KERNEL_SIGMAS = 4.0
        private const val GRAY_LEVELS = 256

        /** Normalised Gaussian weights for [sigma], reaching [KERNEL_SIGMAS] sigmas each way; no blur for 0. */
        internal fun gaussianKernel(sigma: Double): DoubleArray {
            if (sigma <= 0.0) return doubleArrayOf(1.0)
            val radius = ceil(KERNEL_SIGMAS * sigma).toInt()
            val weights = DoubleArray(2 * radius + 1) { i -> exp(-(i - radius).toDouble().pow(2) / (2 * sigma * sigma)) }
            val total = weights.sum()
            return DoubleArray(weights.size) { weights[it] / total }
        }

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
