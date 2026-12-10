package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.model.Cell

enum class RefusalReason {
    WRONG_SHAPE,
    ORIENTATION_UNCLEAR,
    NOT_ALIGNED,
}

/** The photo can't be read safely; the user has to take it again. */
class SectionNotReadableException(
    val reason: RefusalReason,
) : Exception("Section not readable: $reason")

/**
 * One bubble, at its layout position ([fx], [fy] as fractions of the upright crop). [counted] and
 * [unsure] are the reader's own decisions.
 */
data class BubbleRead(
    val fx: Double,
    val fy: Double,
    val score: Double,
    val counted: Boolean,
    val unsure: Boolean,
    val far: Boolean,
) {
    /**
     * A counted bubble the reader was not sure of: the user should check it (orange ring). A bubble
     * that is not counted is never shown to check, even when its score was close to the threshold.
     */
    val toCheck: Boolean get() = counted && unsure
}

/** [toCheck] is true when one of the cell's counted bubbles is to check. */
data class CellRead(
    val cell: Cell,
    val count: Int,
    val toCheck: Boolean,
)

data class SectionRead(
    val cells: List<CellRead>,
    val bubbles: List<BubbleRead>,
    val upsideDown: Boolean,
) {
    /** Bubbles the user should check: each is shown with an orange ring. */
    val uncertainMarkCount: Int get() = bubbles.count { it.toCheck }
}

/** An 8-bit gray image, one value (0 to 255) per pixel, row by row. */
class GrayImage(
    val width: Int,
    val height: Int,
    val pixels: IntArray,
) {
    init {
        require(width > 0 && height > 0 && pixels.size == width * height) { "Image size doesn't match its pixels" }
    }

    /** The pixel at ([x], [y]); reads outside the image return the nearest edge pixel. */
    fun at(
        x: Int,
        y: Int,
    ): Int = pixels[y.coerceIn(0, height - 1) * width + x.coerceIn(0, width - 1)]

    fun rotated180(): GrayImage = GrayImage(width, height, IntArray(pixels.size) { pixels[pixels.size - 1 - it] })
}
