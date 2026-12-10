package org.dhis2.mobile.omrocr.ui.state

import androidx.compose.ui.graphics.ImageBitmap
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.mockito.kotlin.mock
import kotlin.test.Test
import kotlin.test.assertEquals

class SectionScanTest {
    @Test
    fun listsEveryCellInPaperOrderWithoutTheSectionName() {
        val scan =
            scan(
                ScannedDataValue("de1", "coc1", "3", cellKey = "B | Children vaccinated | Boys | 0-11m"),
                ScannedDataValue("de1", "coc2", "0", cellKey = "B | Children vaccinated | Girls | 0-11m"),
                ScannedDataValue("de2", "coc1", "12", cellKey = "C | BCG | Boys", toCheck = true),
            )

        assertEquals(
            listOf(
                CellCount(label = "Children vaccinated · Boys · 0-11m", count = "3", toCheck = false),
                CellCount(label = "Children vaccinated · Girls · 0-11m", count = "0", toCheck = false),
                CellCount(label = "BCG · Boys", count = "12", toCheck = true),
            ),
            scan.cellCounts,
        )
        assertEquals(listOf(false, true, false), scan.cellCounts.map { it.isEmpty })
    }

    @Test
    fun keepsAKeyWithoutSectionAsItIsAndSkipsValuesWithoutKey() {
        val scan =
            scan(
                ScannedDataValue("de1", "coc1", "4", cellKey = "Visits"),
                ScannedDataValue("de2", "coc1", "5"),
            )

        assertEquals(listOf(CellCount(label = "Visits", count = "4", toCheck = false)), scan.cellCounts)
    }

    private fun scan(vararg values: ScannedDataValue) = SectionScan(previewImage = mock<ImageBitmap>(), values = values.toList())
}
