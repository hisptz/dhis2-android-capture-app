package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.math.hypot
import kotlin.math.roundToInt

/**
 * Draws a printed section at its work size: white paper, a black title in the title box and a black
 * ring around every bubble. [scale] is the bubble size relative to the RI bubble.
 */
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

    /** Shades the bubbles of [cellIndex], the first [count] in reading order, with gray [level]. */
    fun shade(
        cellIndex: Int,
        count: Int,
        level: Int = SHADE,
        shiftX: Int = 0,
    ): SyntheticSection {
        cellCentres(cellIndex).take(count).forEach { (x, y) -> disk(x + shiftX, y, 0.0, FILL_RADIUS * scale, level) }
        return this
    }

    fun image(): GrayImage = GrayImage(width, height, pixels.copyOf())

    private fun bubbleCentres(): List<Pair<Int, Int>> = section.cells.indices.flatMap { cellCentres(it) }

    private fun cellCentres(cellIndex: Int): List<Pair<Int, Int>> {
        val cell = section.cells[cellIndex]
        return cell.rowsY.flatMap { fy ->
            section.columnGroups[cell.columnGroup].map { fx -> (fx * width).roundToInt() to (fy * height).roundToInt() }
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
        private const val RING_INNER = 10.5
        private const val RING_OUTER = 12.5
        private const val FILL_RADIUS = 9.0
    }
}
