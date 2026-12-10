package org.dhis2.mobile.omrocr.omr.model

data class FractionBox(
    val left: Double,
    val right: Double,
    val top: Double,
    val bottom: Double,
)

/**
 * One printed value of a section: the bubbles on [rowsY] in the column group [columnGroup].
 *
 * [key] is `"<section id> | <printed row> | <printed column>"`, in the words printed on paper. It
 * is unique in its form and is what the form's id file maps to DHIS2 ids.
 */
data class Cell(
    val key: String,
    val rowsY: List<Double>,
    val columnGroup: Int,
)

/**
 * One printed tally section, framed by four corner markers.
 *
 * Every position is a fraction of the crop the camera produces (cut along the outer edges of the
 * marker rings): x of its width, y of its height.
 */
data class PaperSection(
    val id: String,
    val title: String,
    val bubbles: BubbleSpec,
    val workWidth: Int,
    val workHeight: Int,
    val aspect: Double,
    val columnGroups: List<List<Double>>,
    val titleBox: FractionBox,
    val cells: List<Cell>,
) {
    val bubbleCount: Int get() = cells.sumOf { it.rowsY.size * columnGroups[it.columnGroup].size }
}
