package org.dhis2.mobile.omrocr.omr.model

data class FractionBox(
    val left: Double,
    val right: Double,
    val top: Double,
    val bottom: Double,
)

/** One printed value: the bubbles on [rowsY], each row in its [rowColumnGroups] entry; [key] is "<section> | <row> | <column>". */
data class Cell(
    val key: String,
    val rowsY: List<Double>,
    val columnGroup: Int,
    val rowColumnGroups: List<Int> = List(rowsY.size) { columnGroup },
)

/** One printed tally section; positions are fractions of the crop between its corner markers. */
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
    val bubbleCount: Int get() = cells.sumOf { cell -> cell.rowColumnGroups.sumOf { columnGroups[it].size } }
}
