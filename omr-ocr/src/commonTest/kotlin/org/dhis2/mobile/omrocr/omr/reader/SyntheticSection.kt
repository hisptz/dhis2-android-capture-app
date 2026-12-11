package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.math.hypot
import kotlin.math.roundToInt

/** Draws a section at its work size: white paper, black title and rings; [scale] sizes the bubbles. */
class SyntheticSection(
    private val section: PaperSection,
    private val scale: Double = 1.0,
    ringShiftX: Int = 0,
    drawTitle: Boolean = true,
) {
    val width = section.workWidth
    val height = section.workHeight
    private val pixels = IntArray(width * height) { PAPER }

    init {
        if (drawTitle) {
            with(section.titleBox) {
                fill((left * width).roundToInt(), (right * width).roundToInt(), (top * height).roundToInt(), (bottom * height).roundToInt())
            }
        }
        bubbleCentres().forEach { (x, y) ->
            disk(x + ringShiftX, y, RING_INNER * scale, RING_OUTER * scale, INK)
        }
    }

    /** Shades the first [count] bubbles of [cellIndex] out to [radius], leaving a [hollow] paper centre. */
    fun shade(
        cellIndex: Int,
        count: Int,
        level: Int = SHADE,
        shiftX: Int = 0,
        hollow: Double = 0.0,
        radius: Double = FILL_RADIUS,
    ): SyntheticSection {
        cellCentres(cellIndex).take(count).forEach { (x, y) -> disk(x + shiftX, y, hollow * scale, radius * scale, level) }
        return this
    }

    /** Prints a dotted gray background behind the bubbles of [cellIndex], like the gray rows of a sheet. */
    fun dottedRow(cellIndex: Int): SyntheticSection {
        val centres = cellCentres(cellIndex)
        val reach = (ROW_HALF_HEIGHT * scale).roundToInt()
        val top = centres.minOf { it.second } - reach
        val bottom = centres.maxOf { it.second } + reach
        for (y in top..bottom) {
            for (x in 0 until width) {
                if (y in 0 until height && x % DOT_STEP == 0 && y % DOT_STEP == 0 &&
                    pixels[y * width + x] == PAPER
                ) {
                    pixels[y * width + x] = DOT
                }
            }
        }
        return this
    }

    /** Prints a faint two-stroke number in the middle of the bubbles of [cellIndex]. */
    fun printNumbers(cellIndex: Int): SyntheticSection {
        val half = (NUMBER_HALF_SIZE * scale).roundToInt()
        cellCentres(cellIndex).forEach { (x, y) ->
            for (d in -half..half) {
                for (w in 0 until NUMBER_STROKE) {
                    pixels[(y + d) * width + x - half / 2 + w] = NUMBER
                    pixels[(y + d) * width + x + half / 2 + w] = NUMBER
                }
            }
        }
        return this
    }

    fun image(): GrayImage = GrayImage(width, height, pixels.copyOf())

    private fun bubbleCentres(): List<Pair<Int, Int>> = section.cells.indices.flatMap { cellCentres(it) }

    private fun cellCentres(cellIndex: Int): List<Pair<Int, Int>> {
        val cell = section.cells[cellIndex]
        return cell.rowsY.indices.flatMap { row ->
            section.columnGroups[cell.rowColumnGroups[row]].map { fx ->
                (fx * width).roundToInt() to (cell.rowsY[row] * height).roundToInt()
            }
        }
    }

    private fun fill(
        x0: Int,
        x1: Int,
        y0: Int,
        y1: Int,
    ) {
        for (y in y0 until y1) for (x in x0 until x1) pixels[y * width + x] = INK
    }

    private fun disk(
        cx: Int,
        cy: Int,
        from: Double,
        to: Double,
        level: Int,
    ) {
        val r = to.toInt() + 1
        for (y in cy - r..cy + r) {
            for (x in cx - r..cx + r) {
                if (x !in 0 until width || y !in 0 until height) continue
                val d = hypot((x - cx).toDouble(), (y - cy).toDouble())
                if (d in from..to) pixels[y * width + x] = level
            }
        }
    }

    companion object {
        const val PAPER = 255
        const val INK = 0
        const val SHADE = 60
        const val PENCIL = 170
        private const val DOT = 110
        private const val DOT_STEP = 3
        private const val ROW_HALF_HEIGHT = 16.0
        private const val NUMBER = 175
        private const val NUMBER_STROKE = 2
        private const val NUMBER_HALF_SIZE = 4.0
        private const val RING_INNER = 10.5
        private const val RING_OUTER = 12.5
        const val FILL_RADIUS = 9.0
    }
}
