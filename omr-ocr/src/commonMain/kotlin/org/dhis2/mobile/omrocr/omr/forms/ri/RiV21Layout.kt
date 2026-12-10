package org.dhis2.mobile.omrocr.omr.forms.ri

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.Cell
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection

/** RI v2.1 bubble positions (sections B to G) as fractions of the app's crop, measured on 63 real photos. */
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
                    listOf(0.03475, 0.08136, 0.12797, 0.17458, 0.22119, 0.27458, 0.32119, 0.36737, 0.41441, 0.46102),
                    listOf(0.54068, 0.58729, 0.6339, 0.67966, 0.72627, 0.77881, 0.82542, 0.87203, 0.91949, 0.9661),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0365, bottom = 0.1176),
            cells =
                listOf(
                    Cell("B | Children vaccinated | Boys | 0-11m", rowsY = listOf(0.19324, 0.26757, 0.34189), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 0-11m", rowsY = listOf(0.19324, 0.26757, 0.34189), columnGroup = 1),
                    Cell("B | Children vaccinated | Boys | 12-23m", rowsY = listOf(0.42703, 0.5, 0.57432), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 12-23m", rowsY = listOf(0.42703, 0.5, 0.57432), columnGroup = 1),
                    Cell("B | Children vaccinated | Boys | 24-59m", rowsY = listOf(0.65946, 0.73243, 0.80676), columnGroup = 0),
                    Cell("B | Children vaccinated | Girls | 24-59m", rowsY = listOf(0.65946, 0.73243, 0.80676), columnGroup = 1),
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
                    listOf(0.03475, 0.08136, 0.12797, 0.17373, 0.22034, 0.27288, 0.31949, 0.3661, 0.41271, 0.45932),
                    listOf(0.53898, 0.58559, 0.6322, 0.67881, 0.72542, 0.77881, 0.82542, 0.87203, 0.91864, 0.9661),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0221, bottom = 0.0733),
            cells =
                listOf(
                    Cell("C | BCG | Boys", rowsY = listOf(0.12947), columnGroup = 0),
                    Cell("C | BCG | Girls", rowsY = listOf(0.12947), columnGroup = 1),
                    Cell("C | OPV 0 | Boys", rowsY = listOf(0.18313), columnGroup = 0),
                    Cell("C | OPV 0 | Girls", rowsY = listOf(0.18313), columnGroup = 1),
                    Cell("C | OPV 1 | Boys", rowsY = listOf(0.2368), columnGroup = 0),
                    Cell("C | OPV 1 | Girls", rowsY = listOf(0.2368), columnGroup = 1),
                    Cell("C | OPV 2 | Boys", rowsY = listOf(0.29046), columnGroup = 0),
                    Cell("C | OPV 2 | Girls", rowsY = listOf(0.29046), columnGroup = 1),
                    Cell("C | OPV 3 | Boys", rowsY = listOf(0.34327), columnGroup = 0),
                    Cell("C | OPV 3 | Girls", rowsY = listOf(0.34327), columnGroup = 1),
                    Cell("C | IPV 1 | Boys", rowsY = listOf(0.39693), columnGroup = 0),
                    Cell("C | IPV 1 | Girls", rowsY = listOf(0.39693), columnGroup = 1),
                    Cell("C | IPV 2 | Boys", rowsY = listOf(0.44974), columnGroup = 0),
                    Cell("C | IPV 2 | Girls", rowsY = listOf(0.44974), columnGroup = 1),
                    Cell("C | Penta 1 | Boys", rowsY = listOf(0.50341), columnGroup = 0),
                    Cell("C | Penta 1 | Girls", rowsY = listOf(0.50341), columnGroup = 1),
                    Cell("C | Penta 2 | Boys", rowsY = listOf(0.55622), columnGroup = 0),
                    Cell("C | Penta 2 | Girls", rowsY = listOf(0.55622), columnGroup = 1),
                    Cell("C | Penta 3 | Boys", rowsY = listOf(0.60945), columnGroup = 0),
                    Cell("C | Penta 3 | Girls", rowsY = listOf(0.60945), columnGroup = 1),
                    Cell("C | PCV 1 | Boys", rowsY = listOf(0.66269), columnGroup = 0),
                    Cell("C | PCV 1 | Girls", rowsY = listOf(0.66269), columnGroup = 1),
                    Cell("C | PCV 2 | Boys", rowsY = listOf(0.71635), columnGroup = 0),
                    Cell("C | PCV 2 | Girls", rowsY = listOf(0.71635), columnGroup = 1),
                    Cell("C | PCV 3 | Boys", rowsY = listOf(0.77002), columnGroup = 0),
                    Cell("C | PCV 3 | Girls", rowsY = listOf(0.77002), columnGroup = 1),
                    Cell("C | Rota 1 | Boys", rowsY = listOf(0.82283), columnGroup = 0),
                    Cell("C | Rota 1 | Girls", rowsY = listOf(0.82283), columnGroup = 1),
                    Cell("C | Rota 2 | Boys", rowsY = listOf(0.87692), columnGroup = 0),
                    Cell("C | Rota 2 | Girls", rowsY = listOf(0.87692), columnGroup = 1),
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
                    listOf(0.03475, 0.0822, 0.12881, 0.17542, 0.22288, 0.27542, 0.32203, 0.36864, 0.41525, 0.46186),
                    listOf(0.54153, 0.58814, 0.6339, 0.68051, 0.72627, 0.77881, 0.82542, 0.87203, 0.91864, 0.96525),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.022, bottom = 0.0728),
            cells =
                listOf(
                    Cell("D | BCG | Boys", rowsY = listOf(0.12944), columnGroup = 0),
                    Cell("D | BCG | Girls", rowsY = listOf(0.12944), columnGroup = 1),
                    Cell("D | OPV 1 | Boys", rowsY = listOf(0.18232), columnGroup = 0),
                    Cell("D | OPV 1 | Girls", rowsY = listOf(0.18232), columnGroup = 1),
                    Cell("D | OPV 2 | Boys", rowsY = listOf(0.23519), columnGroup = 0),
                    Cell("D | OPV 2 | Girls", rowsY = listOf(0.23519), columnGroup = 1),
                    Cell("D | OPV 3 | Boys", rowsY = listOf(0.28849), columnGroup = 0),
                    Cell("D | OPV 3 | Girls", rowsY = listOf(0.28849), columnGroup = 1),
                    Cell("D | IPV 1 | Boys", rowsY = listOf(0.34179), columnGroup = 0),
                    Cell("D | IPV 1 | Girls", rowsY = listOf(0.34179), columnGroup = 1),
                    Cell("D | IPV 2 | Boys", rowsY = listOf(0.39425), columnGroup = 0),
                    Cell("D | IPV 2 | Girls", rowsY = listOf(0.39425), columnGroup = 1),
                    Cell("D | Penta 1 | Boys", rowsY = listOf(0.4467), columnGroup = 0),
                    Cell("D | Penta 1 | Girls", rowsY = listOf(0.4467), columnGroup = 1),
                    Cell("D | Penta 2 | Boys", rowsY = listOf(0.5), columnGroup = 0),
                    Cell("D | Penta 2 | Girls", rowsY = listOf(0.5), columnGroup = 1),
                    Cell("D | Penta 3 | Boys", rowsY = listOf(0.55245), columnGroup = 0),
                    Cell("D | Penta 3 | Girls", rowsY = listOf(0.55245), columnGroup = 1),
                    Cell("D | PCV 1 | Boys", rowsY = listOf(0.60575), columnGroup = 0),
                    Cell("D | PCV 1 | Girls", rowsY = listOf(0.60575), columnGroup = 1),
                    Cell("D | PCV 2 | Boys", rowsY = listOf(0.65821), columnGroup = 0),
                    Cell("D | PCV 2 | Girls", rowsY = listOf(0.65821), columnGroup = 1),
                    Cell("D | PCV 3 | Boys", rowsY = listOf(0.71066), columnGroup = 0),
                    Cell("D | PCV 3 | Girls", rowsY = listOf(0.71066), columnGroup = 1),
                    Cell("D | Rota 1 | Boys", rowsY = listOf(0.76396), columnGroup = 0),
                    Cell("D | Rota 1 | Girls", rowsY = listOf(0.76396), columnGroup = 1),
                    Cell("D | Rota 2 | Boys", rowsY = listOf(0.81726), columnGroup = 0),
                    Cell("D | Rota 2 | Girls", rowsY = listOf(0.81726), columnGroup = 1),
                    Cell("D | MR 1 | Boys", rowsY = listOf(0.87056), columnGroup = 0),
                    Cell("D | MR 1 | Girls", rowsY = listOf(0.87056), columnGroup = 1),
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
                    listOf(0.03475, 0.08136, 0.12797, 0.17458, 0.22034, 0.27288, 0.31949, 0.3661, 0.41271, 0.45932),
                    listOf(0.53898, 0.58559, 0.6322, 0.67881, 0.72542, 0.77881, 0.82542, 0.87203, 0.91864, 0.96525),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.0232, bottom = 0.0747),
            cells =
                listOf(
                    Cell("E | OPV 1 | Boys", rowsY = listOf(0.12371), columnGroup = 0),
                    Cell("E | OPV 1 | Girls", rowsY = listOf(0.12371), columnGroup = 1),
                    Cell("E | OPV 2 | Boys", rowsY = listOf(0.17784), columnGroup = 0),
                    Cell("E | OPV 2 | Girls", rowsY = listOf(0.17784), columnGroup = 1),
                    Cell("E | OPV 3 | Boys", rowsY = listOf(0.2311), columnGroup = 0),
                    Cell("E | OPV 3 | Girls", rowsY = listOf(0.2311), columnGroup = 1),
                    Cell("E | IPV 1 | Boys", rowsY = listOf(0.28522), columnGroup = 0),
                    Cell("E | IPV 1 | Girls", rowsY = listOf(0.28522), columnGroup = 1),
                    Cell("E | IPV 2 | Boys", rowsY = listOf(0.33849), columnGroup = 0),
                    Cell("E | IPV 2 | Girls", rowsY = listOf(0.33849), columnGroup = 1),
                    Cell("E | Penta 1 | Boys", rowsY = listOf(0.39261), columnGroup = 0),
                    Cell("E | Penta 1 | Girls", rowsY = listOf(0.39261), columnGroup = 1),
                    Cell("E | Penta 2 | Boys", rowsY = listOf(0.44588), columnGroup = 0),
                    Cell("E | Penta 2 | Girls", rowsY = listOf(0.44588), columnGroup = 1),
                    Cell("E | Penta 3 | Boys", rowsY = listOf(0.49914), columnGroup = 0),
                    Cell("E | Penta 3 | Girls", rowsY = listOf(0.49914), columnGroup = 1),
                    Cell("E | PCV 1 | Boys", rowsY = listOf(0.55326), columnGroup = 0),
                    Cell("E | PCV 1 | Girls", rowsY = listOf(0.55326), columnGroup = 1),
                    Cell("E | PCV 2 | Boys", rowsY = listOf(0.60653), columnGroup = 0),
                    Cell("E | PCV 2 | Girls", rowsY = listOf(0.60653), columnGroup = 1),
                    Cell("E | PCV 3 | Boys", rowsY = listOf(0.65979), columnGroup = 0),
                    Cell("E | PCV 3 | Girls", rowsY = listOf(0.65979), columnGroup = 1),
                    Cell("E | Rota 1 | Boys", rowsY = listOf(0.71392), columnGroup = 0),
                    Cell("E | Rota 1 | Girls", rowsY = listOf(0.71392), columnGroup = 1),
                    Cell("E | Rota 2 | Boys", rowsY = listOf(0.76718), columnGroup = 0),
                    Cell("E | Rota 2 | Girls", rowsY = listOf(0.76718), columnGroup = 1),
                    Cell("E | MR 1 | Boys", rowsY = listOf(0.82131), columnGroup = 0),
                    Cell("E | MR 1 | Girls", rowsY = listOf(0.82131), columnGroup = 1),
                    Cell("E | MR 2 | Boys", rowsY = listOf(0.87543), columnGroup = 0),
                    Cell("E | MR 2 | Girls", rowsY = listOf(0.87543), columnGroup = 1),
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
                    listOf(0.03475, 0.0822, 0.12966, 0.17627, 0.22288, 0.27542, 0.32203, 0.36864, 0.41525, 0.46186),
                    listOf(0.54195, 0.58814, 0.63475, 0.68136, 0.72712, 0.77966, 0.82627, 0.87288, 0.92034, 0.96695),
                ),
            titleBox = FractionBox(left = 0.0974, right = 0.2904, top = 0.026, bottom = 0.0837),
            cells =
                listOf(
                    Cell("F | OPV 1 | Boys", rowsY = listOf(0.13846), columnGroup = 0),
                    Cell("F | OPV 1 | Girls", rowsY = listOf(0.13846), columnGroup = 1),
                    Cell("F | OPV 2 | Boys", rowsY = listOf(0.19904), columnGroup = 0),
                    Cell("F | OPV 2 | Girls", rowsY = listOf(0.19904), columnGroup = 1),
                    Cell("F | OPV 3 | Boys", rowsY = listOf(0.25962), columnGroup = 0),
                    Cell("F | OPV 3 | Girls", rowsY = listOf(0.25962), columnGroup = 1),
                    Cell("F | IPV 1 | Boys", rowsY = listOf(0.32019), columnGroup = 0),
                    Cell("F | IPV 1 | Girls", rowsY = listOf(0.32019), columnGroup = 1),
                    Cell("F | IPV 2 | Boys", rowsY = listOf(0.37981), columnGroup = 0),
                    Cell("F | IPV 2 | Girls", rowsY = listOf(0.37981), columnGroup = 1),
                    Cell("F | Penta 1 | Boys", rowsY = listOf(0.44038), columnGroup = 0),
                    Cell("F | Penta 1 | Girls", rowsY = listOf(0.44038), columnGroup = 1),
                    Cell("F | Penta 2 | Boys", rowsY = listOf(0.50096), columnGroup = 0),
                    Cell("F | Penta 2 | Girls", rowsY = listOf(0.50096), columnGroup = 1),
                    Cell("F | Penta 3 | Boys", rowsY = listOf(0.56058), columnGroup = 0),
                    Cell("F | Penta 3 | Girls", rowsY = listOf(0.56058), columnGroup = 1),
                    Cell("F | PCV 1 | Boys", rowsY = listOf(0.62019), columnGroup = 0),
                    Cell("F | PCV 1 | Girls", rowsY = listOf(0.62019), columnGroup = 1),
                    Cell("F | PCV 2 | Boys", rowsY = listOf(0.68077), columnGroup = 0),
                    Cell("F | PCV 2 | Girls", rowsY = listOf(0.68077), columnGroup = 1),
                    Cell("F | PCV 3 | Boys", rowsY = listOf(0.74038), columnGroup = 0),
                    Cell("F | PCV 3 | Girls", rowsY = listOf(0.74038), columnGroup = 1),
                    Cell("F | MR 1 | Boys", rowsY = listOf(0.80096), columnGroup = 0),
                    Cell("F | MR 1 | Girls", rowsY = listOf(0.80096), columnGroup = 1),
                    Cell("F | MR 2 | Boys", rowsY = listOf(0.86154), columnGroup = 0),
                    Cell("F | MR 2 | Girls", rowsY = listOf(0.86154), columnGroup = 1),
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
                    Cell("G | Long waiting times", rowsY = listOf(0.20665, 0.28613), columnGroup = 0),
                    Cell("G | Unwell child", rowsY = listOf(0.20665, 0.28613), columnGroup = 1),
                    Cell("G | Vaccine stockouts", rowsY = listOf(0.37572, 0.4552), columnGroup = 0),
                    Cell("G | Fear of injection", rowsY = listOf(0.37572, 0.4552), columnGroup = 1),
                    Cell("G | Need to open multi dose vial", rowsY = listOf(0.5448, 0.62428), columnGroup = 0),
                    Cell("G | Fear of adverse effect", rowsY = listOf(0.5448, 0.62428), columnGroup = 1),
                    Cell("G | Other", rowsY = listOf(0.71387, 0.79335), columnGroup = 0),
                    Cell("G | Caregiver refusal", rowsY = listOf(0.71387, 0.79335), columnGroup = 1),
                ),
        )

    val SECTIONS = listOf(SECTION_B, SECTION_C, SECTION_D, SECTION_E, SECTION_F, SECTION_G)
}
