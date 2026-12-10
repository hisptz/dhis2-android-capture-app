package org.dhis2.mobile.omrocr.omr.forms.ri

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.Cell
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection

/**
 * Where the tally bubbles of the FARID RI Smart Tally Sheet v2.1 are printed, sections B to G.
 *
 * Measured from the printed sheet: x is a fraction of the section crop's width, y of its height.
 * `columnGroups[0]` is the left group (Boys, or the left reason in G) and `columnGroups[1]` the right
 * one. The work size is the section at 200 dpi; the reader resizes every crop to exactly that.
 *
 * No DHIS2 id belongs here: cells are named by what is printed, and [RiV21Dhis2Ids] maps each name
 * to its ids. Never edit a key or a position to move a value to another data element.
 */
internal object RiV21Layout {
    val SECTION_B =
        PaperSection(
            id = "B",
            title = "B - Children vaccinated",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 590,
            workHeight = 370,
            aspect = 1.5959,
            columnGroups =
                listOf(
                    listOf(0.03302, 0.08044, 0.12616, 0.17358, 0.221, 0.2735, 0.31922, 0.36664, 0.41406, 0.45978),
                    listOf(0.53937, 0.58679, 0.63251, 0.67993, 0.72566, 0.77985, 0.82557, 0.87299, 0.91871, 0.96613),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0365, bottom = 0.1176),
            cells =
                listOf(
                    Cell("B | Children vaccinated | Boys | 0-11m", rowsY = listOf(0.19054, 0.26351, 0.33919), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 0-11m", rowsY = listOf(0.19054, 0.26351, 0.33919), columnGroup = 1),
                    Cell("B | Children vaccinated | Boys | 12-23m", rowsY = listOf(0.42568, 0.50135, 0.57432), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 12-23m", rowsY = listOf(0.42568, 0.50135, 0.57432), columnGroup = 1),
                    Cell("B | Children vaccinated | Boys | 24-59m", rowsY = listOf(0.66081, 0.73378, 0.80946), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 24-59m", rowsY = listOf(0.66081, 0.73378, 0.80946), columnGroup = 1),
                ),
        )

    val SECTION_C =
        PaperSection(
            id = "C",
            title = "C - Vaccinations (0-5m)",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 590,
            workHeight = 587,
            aspect = 1.006,
            columnGroups =
                listOf(
                    listOf(0.03302, 0.08044, 0.12616, 0.17358, 0.221, 0.2735, 0.31922, 0.36664, 0.41406, 0.45978),
                    listOf(0.53937, 0.58679, 0.63251, 0.67993, 0.72566, 0.77985, 0.82557, 0.87299, 0.91871, 0.96613),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0221, bottom = 0.0733),
            cells =
                listOf(
                    Cell("C | BCG | Boys", rowsY = listOf(0.12777), columnGroup = 0),
                    Cell("C | BCG | Girls", rowsY = listOf(0.12777), columnGroup = 1),
                    Cell("C | OPV 0 | Boys", rowsY = listOf(0.18228), columnGroup = 0),
                    Cell("C | OPV 0 | Girls", rowsY = listOf(0.18228), columnGroup = 1),
                    Cell("C | OPV 1 | Boys", rowsY = listOf(0.23509), columnGroup = 0),
                    Cell("C | OPV 1 | Girls", rowsY = listOf(0.23509), columnGroup = 1),
                    Cell("C | OPV 2 | Boys", rowsY = listOf(0.2879), columnGroup = 0),
                    Cell("C | OPV 2 | Girls", rowsY = listOf(0.2879), columnGroup = 1),
                    Cell("C | OPV 3 | Boys", rowsY = listOf(0.34242), columnGroup = 0),
                    Cell("C | OPV 3 | Girls", rowsY = listOf(0.34242), columnGroup = 1),
                    Cell("C | IPV 1 | Boys", rowsY = listOf(0.39693), columnGroup = 0),
                    Cell("C | IPV 1 | Girls", rowsY = listOf(0.39693), columnGroup = 1),
                    Cell("C | IPV 2 | Boys", rowsY = listOf(0.44974), columnGroup = 0),
                    Cell("C | IPV 2 | Girls", rowsY = listOf(0.44974), columnGroup = 1),
                    Cell("C | Penta 1 | Boys", rowsY = listOf(0.50256), columnGroup = 0),
                    Cell("C | Penta 1 | Girls", rowsY = listOf(0.50256), columnGroup = 1),
                    Cell("C | Penta 2 | Boys", rowsY = listOf(0.55877), columnGroup = 0),
                    Cell("C | Penta 2 | Girls", rowsY = listOf(0.55877), columnGroup = 1),
                    Cell("C | Penta 3 | Boys", rowsY = listOf(0.61158), columnGroup = 0),
                    Cell("C | Penta 3 | Girls", rowsY = listOf(0.61158), columnGroup = 1),
                    Cell("C | PCV 1 | Boys", rowsY = listOf(0.6644), columnGroup = 0),
                    Cell("C | PCV 1 | Girls", rowsY = listOf(0.6644), columnGroup = 1),
                    Cell("C | PCV 2 | Boys", rowsY = listOf(0.71721), columnGroup = 0),
                    Cell("C | PCV 2 | Girls", rowsY = listOf(0.71721), columnGroup = 1),
                    Cell("C | PCV 3 | Boys", rowsY = listOf(0.77172), columnGroup = 0),
                    Cell("C | PCV 3 | Girls", rowsY = listOf(0.77172), columnGroup = 1),
                    Cell("C | Rota 1 | Boys", rowsY = listOf(0.82624), columnGroup = 0),
                    Cell("C | Rota 1 | Girls", rowsY = listOf(0.82624), columnGroup = 1),
                    Cell("C | Rota 2 | Boys", rowsY = listOf(0.87905), columnGroup = 0),
                    Cell("C | Rota 2 | Girls", rowsY = listOf(0.87905), columnGroup = 1),
                ),
        )

    val SECTION_D =
        PaperSection(
            id = "D",
            title = "D - Vaccinations (6-11m)",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 590,
            workHeight = 591,
            aspect = 0.9992,
            columnGroups =
                listOf(
                    listOf(0.03302, 0.08044, 0.12616, 0.17358, 0.221, 0.2735, 0.31922, 0.36664, 0.41406, 0.45978),
                    listOf(0.53937, 0.58679, 0.63251, 0.67993, 0.72566, 0.77985, 0.82557, 0.87299, 0.91871, 0.96613),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.022, bottom = 0.0728),
            cells =
                listOf(
                    Cell("D | BCG | Boys", rowsY = listOf(0.1269), columnGroup = 0),
                    Cell("D | BCG | Girls", rowsY = listOf(0.1269), columnGroup = 1),
                    Cell("D | OPV 1 | Boys", rowsY = listOf(0.18105), columnGroup = 0),
                    Cell("D | OPV 1 | Girls", rowsY = listOf(0.18105), columnGroup = 1),
                    Cell("D | OPV 2 | Boys", rowsY = listOf(0.2335), columnGroup = 0),
                    Cell("D | OPV 2 | Girls", rowsY = listOf(0.2335), columnGroup = 1),
                    Cell("D | OPV 3 | Boys", rowsY = listOf(0.28596), columnGroup = 0),
                    Cell("D | OPV 3 | Girls", rowsY = listOf(0.28596), columnGroup = 1),
                    Cell("D | IPV 1 | Boys", rowsY = listOf(0.3401), columnGroup = 0),
                    Cell("D | IPV 1 | Girls", rowsY = listOf(0.3401), columnGroup = 1),
                    Cell("D | IPV 2 | Boys", rowsY = listOf(0.39425), columnGroup = 0),
                    Cell("D | IPV 2 | Girls", rowsY = listOf(0.39425), columnGroup = 1),
                    Cell("D | Penta 1 | Boys", rowsY = listOf(0.4467), columnGroup = 0),
                    Cell("D | Penta 1 | Girls", rowsY = listOf(0.4467), columnGroup = 1),
                    Cell("D | Penta 2 | Boys", rowsY = listOf(0.49915), columnGroup = 0),
                    Cell("D | Penta 2 | Girls", rowsY = listOf(0.49915), columnGroup = 1),
                    Cell("D | Penta 3 | Boys", rowsY = listOf(0.5533), columnGroup = 0),
                    Cell("D | Penta 3 | Girls", rowsY = listOf(0.5533), columnGroup = 1),
                    Cell("D | PCV 1 | Boys", rowsY = listOf(0.60745), columnGroup = 0),
                    Cell("D | PCV 1 | Girls", rowsY = listOf(0.60745), columnGroup = 1),
                    Cell("D | PCV 2 | Boys", rowsY = listOf(0.6599), columnGroup = 0),
                    Cell("D | PCV 2 | Girls", rowsY = listOf(0.6599), columnGroup = 1),
                    Cell("D | PCV 3 | Boys", rowsY = listOf(0.71235), columnGroup = 0),
                    Cell("D | PCV 3 | Girls", rowsY = listOf(0.71235), columnGroup = 1),
                    Cell("D | Rota 1 | Boys", rowsY = listOf(0.7665), columnGroup = 0),
                    Cell("D | Rota 1 | Girls", rowsY = listOf(0.7665), columnGroup = 1),
                    Cell("D | Rota 2 | Boys", rowsY = listOf(0.82064), columnGroup = 0),
                    Cell("D | Rota 2 | Girls", rowsY = listOf(0.82064), columnGroup = 1),
                    Cell("D | MR 1 | Boys", rowsY = listOf(0.8731), columnGroup = 0),
                    Cell("D | MR 1 | Girls", rowsY = listOf(0.8731), columnGroup = 1),
                ),
        )

    val SECTION_E =
        PaperSection(
            id = "E",
            title = "E - Vaccinations (12-23m)",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 590,
            workHeight = 582,
            aspect = 1.0137,
            columnGroups =
                listOf(
                    listOf(0.03302, 0.08044, 0.12616, 0.17358, 0.221, 0.2735, 0.31922, 0.36664, 0.41406, 0.45978),
                    listOf(0.53937, 0.58679, 0.63251, 0.67993, 0.72566, 0.77985, 0.82557, 0.87299, 0.91871, 0.96613),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0232, bottom = 0.0747),
            cells =
                listOf(
                    Cell("E | OPV 1 | Boys", rowsY = listOf(0.12275), columnGroup = 0),
                    Cell("E | OPV 1 | Girls", rowsY = listOf(0.12275), columnGroup = 1),
                    Cell("E | OPV 2 | Boys", rowsY = listOf(0.17597), columnGroup = 0),
                    Cell("E | OPV 2 | Girls", rowsY = listOf(0.17597), columnGroup = 1),
                    Cell("E | OPV 3 | Boys", rowsY = listOf(0.22918), columnGroup = 0),
                    Cell("E | OPV 3 | Girls", rowsY = listOf(0.22918), columnGroup = 1),
                    Cell("E | IPV 1 | Boys", rowsY = listOf(0.2824), columnGroup = 0),
                    Cell("E | IPV 1 | Girls", rowsY = listOf(0.2824), columnGroup = 1),
                    Cell("E | IPV 2 | Boys", rowsY = listOf(0.33906), columnGroup = 0),
                    Cell("E | IPV 2 | Girls", rowsY = listOf(0.33906), columnGroup = 1),
                    Cell("E | Penta 1 | Boys", rowsY = listOf(0.39227), columnGroup = 0),
                    Cell("E | Penta 1 | Girls", rowsY = listOf(0.39227), columnGroup = 1),
                    Cell("E | Penta 2 | Boys", rowsY = listOf(0.44549), columnGroup = 0),
                    Cell("E | Penta 2 | Girls", rowsY = listOf(0.44549), columnGroup = 1),
                    Cell("E | Penta 3 | Boys", rowsY = listOf(0.49871), columnGroup = 0),
                    Cell("E | Penta 3 | Girls", rowsY = listOf(0.49871), columnGroup = 1),
                    Cell("E | PCV 1 | Boys", rowsY = listOf(0.55536), columnGroup = 0),
                    Cell("E | PCV 1 | Girls", rowsY = listOf(0.55536), columnGroup = 1),
                    Cell("E | PCV 2 | Boys", rowsY = listOf(0.60858), columnGroup = 0),
                    Cell("E | PCV 2 | Girls", rowsY = listOf(0.60858), columnGroup = 1),
                    Cell("E | PCV 3 | Boys", rowsY = listOf(0.6618), columnGroup = 0),
                    Cell("E | PCV 3 | Girls", rowsY = listOf(0.6618), columnGroup = 1),
                    Cell("E | Rota 1 | Boys", rowsY = listOf(0.71502), columnGroup = 0),
                    Cell("E | Rota 1 | Girls", rowsY = listOf(0.71502), columnGroup = 1),
                    Cell("E | Rota 2 | Boys", rowsY = listOf(0.77167), columnGroup = 0),
                    Cell("E | Rota 2 | Girls", rowsY = listOf(0.77167), columnGroup = 1),
                    Cell("E | MR 1 | Boys", rowsY = listOf(0.82489), columnGroup = 0),
                    Cell("E | MR 1 | Girls", rowsY = listOf(0.82489), columnGroup = 1),
                    Cell("E | MR 2 | Boys", rowsY = listOf(0.87811), columnGroup = 0),
                    Cell("E | MR 2 | Girls", rowsY = listOf(0.87811), columnGroup = 1),
                ),
        )

    val SECTION_F =
        PaperSection(
            id = "F",
            title = "F - Vaccinations (24-59m)",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 590,
            workHeight = 520,
            aspect = 1.1367,
            columnGroups =
                listOf(
                    listOf(0.03302, 0.08044, 0.12616, 0.17358, 0.221, 0.2735, 0.31922, 0.36664, 0.41406, 0.45978),
                    listOf(0.53937, 0.58679, 0.63251, 0.67993, 0.72566, 0.77985, 0.82557, 0.87299, 0.91871, 0.96613),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.026, bottom = 0.0837),
            cells =
                listOf(
                    Cell("F | OPV 1 | Boys", rowsY = listOf(0.13763), columnGroup = 0),
                    Cell("F | OPV 1 | Girls", rowsY = listOf(0.13763), columnGroup = 1),
                    Cell("F | OPV 2 | Boys", rowsY = listOf(0.19731), columnGroup = 0),
                    Cell("F | OPV 2 | Girls", rowsY = listOf(0.19731), columnGroup = 1),
                    Cell("F | OPV 3 | Boys", rowsY = listOf(0.25698), columnGroup = 0),
                    Cell("F | OPV 3 | Girls", rowsY = listOf(0.25698), columnGroup = 1),
                    Cell("F | IPV 1 | Boys", rowsY = listOf(0.31665), columnGroup = 0),
                    Cell("F | IPV 1 | Girls", rowsY = listOf(0.31665), columnGroup = 1),
                    Cell("F | IPV 2 | Boys", rowsY = listOf(0.38017), columnGroup = 0),
                    Cell("F | IPV 2 | Girls", rowsY = listOf(0.38017), columnGroup = 1),
                    Cell("F | Penta 1 | Boys", rowsY = listOf(0.43985), columnGroup = 0),
                    Cell("F | Penta 1 | Girls", rowsY = listOf(0.43985), columnGroup = 1),
                    Cell("F | Penta 2 | Boys", rowsY = listOf(0.49952), columnGroup = 0),
                    Cell("F | Penta 2 | Girls", rowsY = listOf(0.49952), columnGroup = 1),
                    Cell("F | Penta 3 | Boys", rowsY = listOf(0.55919), columnGroup = 0),
                    Cell("F | Penta 3 | Girls", rowsY = listOf(0.55919), columnGroup = 1),
                    Cell("F | PCV 1 | Boys", rowsY = listOf(0.62271), columnGroup = 0),
                    Cell("F | PCV 1 | Girls", rowsY = listOf(0.62271), columnGroup = 1),
                    Cell("F | PCV 2 | Boys", rowsY = listOf(0.68239), columnGroup = 0),
                    Cell("F | PCV 2 | Girls", rowsY = listOf(0.68239), columnGroup = 1),
                    Cell("F | PCV 3 | Boys", rowsY = listOf(0.74206), columnGroup = 0),
                    Cell("F | PCV 3 | Girls", rowsY = listOf(0.74206), columnGroup = 1),
                    Cell("F | MR 1 | Boys", rowsY = listOf(0.80173), columnGroup = 0),
                    Cell("F | MR 1 | Girls", rowsY = listOf(0.80173), columnGroup = 1),
                    Cell("F | MR 2 | Boys", rowsY = listOf(0.86526), columnGroup = 0),
                    Cell("F | MR 2 | Girls", rowsY = listOf(0.86526), columnGroup = 1),
                ),
        )

    val SECTION_G =
        PaperSection(
            id = "G",
            title = "G - Missed opportunities",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 354,
            workHeight = 346,
            aspect = 1.0231,
            columnGroups =
                listOf(
                    listOf(0.05501, 0.13399, 0.21016, 0.28914, 0.36812, 0.44429),
                    listOf(0.55712, 0.63329, 0.71227, 0.78843, 0.8646, 0.94358),
                ),
            titleBox = FractionBox(left = 0.1622, right = 0.4838, top = 0.039, bottom = 0.1255),
            cells =
                listOf(
                    Cell("G | Long waiting times", rowsY = listOf(0.20635, 0.28427), columnGroup = 0),
                    Cell("G | Unwell child", rowsY = listOf(0.20635, 0.28427), columnGroup = 1),
                    Cell("G | Vaccine stockouts", rowsY = listOf(0.37662, 0.45455), columnGroup = 0),
                    Cell("G | Fear of injection", rowsY = listOf(0.37662, 0.45455), columnGroup = 1),
                    Cell("G | Need to open multi dose vial", rowsY = listOf(0.54401, 0.62482), columnGroup = 0),
                    Cell("G | Fear of adverse effect", rowsY = listOf(0.54401, 0.62482), columnGroup = 1),
                    Cell("G | Other", rowsY = listOf(0.71429, 0.79509), columnGroup = 0),
                    Cell("G | Caregiver refusal", rowsY = listOf(0.71429, 0.79509), columnGroup = 1),
                ),
        )

    val SECTIONS = listOf(SECTION_B, SECTION_C, SECTION_D, SECTION_E, SECTION_F, SECTION_G)
}
