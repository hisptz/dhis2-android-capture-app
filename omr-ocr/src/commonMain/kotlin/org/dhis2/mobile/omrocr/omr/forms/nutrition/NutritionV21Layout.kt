package org.dhis2.mobile.omrocr.omr.forms.nutrition

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.Cell
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection

/** Nutrition v2.1 bubble positions (sections B to D) from the 2026-01-29 template PDF, corrected on real photos. */
internal object NutritionV21Layout {
    val SECTION_B =
        PaperSection(
            id = "B",
            title = "B - Nutritional assessment",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 480,
            workHeight = 582,
            aspect = 0.8243,
            columnGroups =
                listOf(
                    listOf(0.0408, 0.09814, 0.15548, 0.21282, 0.27016, 0.3357, 0.39304, 0.45038),
                    listOf(0.54868, 0.60602, 0.66336, 0.7207, 0.77804, 0.84357, 0.90091, 0.95826),
                    listOf(0.15548, 0.21282, 0.27016, 0.3357, 0.39304, 0.45038),
                    listOf(0.54868, 0.60602, 0.66336, 0.7207, 0.77804, 0.84357),
                ),
            titleBox = FractionBox(left = 0.1222, right = 0.3592, top = 0.0252, bottom = 0.0766),
            cells =
                listOf(
                    Cell("B | MUAC >12.5 cm | 6-11m | Boys", rowsY = listOf(0.12305, 0.1702), columnGroup = 0),
                    Cell("B | MUAC >12.5 cm | 6-11m | Girls", rowsY = listOf(0.12305, 0.1702), columnGroup = 1),
                    Cell("B | MUAC >12.5 cm | 12-59m | Boys", rowsY = listOf(0.2241, 0.27126, 0.31842), columnGroup = 0),
                    Cell("B | MUAC >12.5 cm | 12-59m | Girls", rowsY = listOf(0.2241, 0.27126, 0.31842), columnGroup = 1),
                    Cell("B | MUAC 11.5-12.5 cm | 6-11m | Boys", rowsY = listOf(0.38579), columnGroup = 0),
                    Cell("B | MUAC 11.5-12.5 cm | 6-11m | Girls", rowsY = listOf(0.38579), columnGroup = 1),
                    Cell("B | MUAC 11.5-12.5 cm | 12-59m | Boys", rowsY = listOf(0.43968, 0.48684), columnGroup = 0),
                    Cell("B | MUAC 11.5-12.5 cm | 12-59m | Girls", rowsY = listOf(0.43968, 0.48684), columnGroup = 1),
                    Cell("B | MUAC <11.5 cm | 6-11m | Boys", rowsY = listOf(0.55421), columnGroup = 0),
                    Cell("B | MUAC <11.5 cm | 6-11m | Girls", rowsY = listOf(0.55421), columnGroup = 1),
                    Cell("B | MUAC <11.5 cm | 12-59m | Boys", rowsY = listOf(0.6081, 0.65526), columnGroup = 0),
                    Cell("B | MUAC <11.5 cm | 12-59m | Girls", rowsY = listOf(0.6081, 0.65526), columnGroup = 1),
                    Cell("B | Bilateral oedema | <6m | Boys", rowsY = listOf(0.72263), columnGroup = 0),
                    Cell("B | Bilateral oedema | <6m | Girls", rowsY = listOf(0.72263), columnGroup = 1),
                    Cell("B | Bilateral oedema | 6-11m | Boys", rowsY = listOf(0.77653), columnGroup = 0),
                    Cell("B | Bilateral oedema | 6-11m | Girls", rowsY = listOf(0.77653), columnGroup = 1),
                    Cell("B | Bilateral oedema | 12-59m | Boys", rowsY = listOf(0.83042, 0.87758), columnGroup = 0),
                    Cell("B | Bilateral oedema | 12-59m | Girls", rowsY = listOf(0.83042, 0.87758), columnGroup = 1),
                    Cell("B | <6m at-risk | Boys", rowsY = listOf(0.93821), columnGroup = 2),
                    Cell("B | <6m at-risk | Girls", rowsY = listOf(0.93821), columnGroup = 3),
                ),
        )

    val SECTION_C =
        PaperSection(
            id = "C",
            title = "C - MAM case management",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 417,
            workHeight = 700,
            aspect = 0.5954,
            columnGroups =
                listOf(
                    listOf(0.0518, 0.1175, 0.18319, 0.24889, 0.31458, 0.38027, 0.44597),
                    listOf(0.55858, 0.62428, 0.68997, 0.75567, 0.82136, 0.88706, 0.95275),
                ),
            titleBox = FractionBox(left = 0.1451, right = 0.4166, top = 0.0192, bottom = 0.0618),
            cells =
                listOf(
                    Cell("C | New admission | 6-11m | Males", rowsY = listOf(0.10036), columnGroup = 0),
                    Cell("C | New admission | 6-11m | Females", rowsY = listOf(0.10036), columnGroup = 1),
                    Cell("C | New admission | 12-59m | Males", rowsY = listOf(0.13949), columnGroup = 0),
                    Cell("C | New admission | 12-59m | Females", rowsY = listOf(0.13949), columnGroup = 1),
                    Cell("C | Relapse | 6-11m | Males", rowsY = listOf(0.18421), columnGroup = 0),
                    Cell("C | Relapse | 6-11m | Females", rowsY = listOf(0.18421), columnGroup = 1),
                    Cell("C | Relapse | 12-59m | Males", rowsY = listOf(0.22334), columnGroup = 0),
                    Cell("C | Relapse | 12-59m | Females", rowsY = listOf(0.22334), columnGroup = 1),
                    Cell("C | Follow-up | 6-11m | Males", rowsY = listOf(0.26806), columnGroup = 0),
                    Cell("C | Follow-up | 6-11m | Females", rowsY = listOf(0.26806), columnGroup = 1),
                    Cell("C | Follow-up | 12-59m | Males", rowsY = listOf(0.30719), columnGroup = 0),
                    Cell("C | Follow-up | 12-59m | Females", rowsY = listOf(0.30719), columnGroup = 1),
                    Cell("C | Returned defaulter | 6-11m | Males", rowsY = listOf(0.35191), columnGroup = 0),
                    Cell("C | Returned defaulter | 6-11m | Females", rowsY = listOf(0.35191), columnGroup = 1),
                    Cell("C | Returned defaulter | 12-59m | Males", rowsY = listOf(0.39104), columnGroup = 0),
                    Cell("C | Returned defaulter | 12-59m | Females", rowsY = listOf(0.39104), columnGroup = 1),
                    Cell("C | Cured (Discharged) | 6-11m | Males", rowsY = listOf(0.43576), columnGroup = 0),
                    Cell("C | Cured (Discharged) | 6-11m | Females", rowsY = listOf(0.43576), columnGroup = 1),
                    Cell("C | Cured (Discharged) | 12-59m | Males", rowsY = listOf(0.47489), columnGroup = 0),
                    Cell("C | Cured (Discharged) | 12-59m | Females", rowsY = listOf(0.47489), columnGroup = 1),
                    Cell("C | Defaulted | 6-11m | Males", rowsY = listOf(0.51961), columnGroup = 0),
                    Cell("C | Defaulted | 6-11m | Females", rowsY = listOf(0.51961), columnGroup = 1),
                    Cell("C | Defaulted | 12-59m | Males", rowsY = listOf(0.55874), columnGroup = 0),
                    Cell("C | Defaulted | 12-59m | Females", rowsY = listOf(0.55874), columnGroup = 1),
                    Cell("C | Died | 6-11m | Males", rowsY = listOf(0.60346), columnGroup = 0),
                    Cell("C | Died | 6-11m | Females", rowsY = listOf(0.60346), columnGroup = 1),
                    Cell("C | Died | 12-59m | Males", rowsY = listOf(0.64259), columnGroup = 0),
                    Cell("C | Died | 12-59m | Females", rowsY = listOf(0.64259), columnGroup = 1),
                    Cell("C | Non-responder | 6-11m | Males", rowsY = listOf(0.68731), columnGroup = 0),
                    Cell("C | Non-responder | 6-11m | Females", rowsY = listOf(0.68731), columnGroup = 1),
                    Cell("C | Non-responder | 12-59m | Males", rowsY = listOf(0.72644), columnGroup = 0),
                    Cell("C | Non-responder | 12-59m | Females", rowsY = listOf(0.72644), columnGroup = 1),
                    Cell("C | Internal transfer (ITFC) | 6-11m | Males", rowsY = listOf(0.77116), columnGroup = 0),
                    Cell("C | Internal transfer (ITFC) | 6-11m | Females", rowsY = listOf(0.77116), columnGroup = 1),
                    Cell("C | Internal transfer (ITFC) | 12-59m | Males", rowsY = listOf(0.81029), columnGroup = 0),
                    Cell("C | Internal transfer (ITFC) | 12-59m | Females", rowsY = listOf(0.81029), columnGroup = 1),
                    Cell("C | Referral (ATFC) | 6-11m | Males", rowsY = listOf(0.85501), columnGroup = 0),
                    Cell("C | Referral (ATFC) | 6-11m | Females", rowsY = listOf(0.85501), columnGroup = 1),
                    Cell("C | Referral (ATFC) | 12-59m | Males", rowsY = listOf(0.89414), columnGroup = 0),
                    Cell("C | Referral (ATFC) | 12-59m | Females", rowsY = listOf(0.89414), columnGroup = 1),
                ),
        )

    val SECTION_D =
        PaperSection(
            id = "D",
            title = "D - SAM case management",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 417,
            workHeight = 700,
            aspect = 0.5954,
            columnGroups =
                listOf(
                    listOf(0.048, 0.11375, 0.17949, 0.24523, 0.31097, 0.37672, 0.44246),
                    listOf(0.55516, 0.62091, 0.68665, 0.75239, 0.81814, 0.88388, 0.94962),
                ),
            titleBox = FractionBox(left = 0.1414, right = 0.4131, top = 0.0189, bottom = 0.0617),
            cells =
                listOf(
                    Cell("D | New admission | 6-11m | Males", rowsY = listOf(0.10023), columnGroup = 0),
                    Cell("D | New admission | 6-11m | Females", rowsY = listOf(0.10023), columnGroup = 1),
                    Cell("D | New admission | 12-59m | Males", rowsY = listOf(0.13941), columnGroup = 0),
                    Cell("D | New admission | 12-59m | Females", rowsY = listOf(0.13941), columnGroup = 1),
                    Cell("D | Relapse | 6-11m | Males", rowsY = listOf(0.18419), columnGroup = 0),
                    Cell("D | Relapse | 6-11m | Females", rowsY = listOf(0.18419), columnGroup = 1),
                    Cell("D | Relapse | 12-59m | Males", rowsY = listOf(0.22338), columnGroup = 0),
                    Cell("D | Relapse | 12-59m | Females", rowsY = listOf(0.22338), columnGroup = 1),
                    Cell("D | Follow-up | 6-11m | Males", rowsY = listOf(0.26816), columnGroup = 0),
                    Cell("D | Follow-up | 6-11m | Females", rowsY = listOf(0.26816), columnGroup = 1),
                    Cell("D | Follow-up | 12-59m | Males", rowsY = listOf(0.30734), columnGroup = 0),
                    Cell("D | Follow-up | 12-59m | Females", rowsY = listOf(0.30734), columnGroup = 1),
                    Cell("D | Returned defaulter | 6-11m | Males", rowsY = listOf(0.35212), columnGroup = 0),
                    Cell("D | Returned defaulter | 6-11m | Females", rowsY = listOf(0.35212), columnGroup = 1),
                    Cell("D | Returned defaulter | 12-59m | Males", rowsY = listOf(0.3913), columnGroup = 0),
                    Cell("D | Returned defaulter | 12-59m | Females", rowsY = listOf(0.3913), columnGroup = 1),
                    Cell("D | Cured (Discharged) | 6-11m | Males", rowsY = listOf(0.43608), columnGroup = 0),
                    Cell("D | Cured (Discharged) | 6-11m | Females", rowsY = listOf(0.43608), columnGroup = 1),
                    Cell("D | Cured (Discharged) | 12-59m | Males", rowsY = listOf(0.47527), columnGroup = 0),
                    Cell("D | Cured (Discharged) | 12-59m | Females", rowsY = listOf(0.47527), columnGroup = 1),
                    Cell("D | Defaulted | 6-11m | Males", rowsY = listOf(0.52005), columnGroup = 0),
                    Cell("D | Defaulted | 6-11m | Females", rowsY = listOf(0.52005), columnGroup = 1),
                    Cell("D | Defaulted | 12-59m | Males", rowsY = listOf(0.55923), columnGroup = 0),
                    Cell("D | Defaulted | 12-59m | Females", rowsY = listOf(0.55923), columnGroup = 1),
                    Cell("D | Died | 6-11m | Males", rowsY = listOf(0.60401), columnGroup = 0),
                    Cell("D | Died | 6-11m | Females", rowsY = listOf(0.60401), columnGroup = 1),
                    Cell("D | Died | 12-59m | Males", rowsY = listOf(0.64319), columnGroup = 0),
                    Cell("D | Died | 12-59m | Females", rowsY = listOf(0.64319), columnGroup = 1),
                    Cell("D | Non-responder | 6-11m | Males", rowsY = listOf(0.68798), columnGroup = 0),
                    Cell("D | Non-responder | 6-11m | Females", rowsY = listOf(0.68798), columnGroup = 1),
                    Cell("D | Non-responder | 12-59m | Males", rowsY = listOf(0.72716), columnGroup = 0),
                    Cell("D | Non-responder | 12-59m | Females", rowsY = listOf(0.72716), columnGroup = 1),
                    Cell("D | Internal transfer (ITFC) | 6-11m | Males", rowsY = listOf(0.77194), columnGroup = 0),
                    Cell("D | Internal transfer (ITFC) | 6-11m | Females", rowsY = listOf(0.77194), columnGroup = 1),
                    Cell("D | Internal transfer (ITFC) | 12-59m | Males", rowsY = listOf(0.81112), columnGroup = 0),
                    Cell("D | Internal transfer (ITFC) | 12-59m | Females", rowsY = listOf(0.81112), columnGroup = 1),
                    Cell("D | Referral (ATFC) | 6-11m | Males", rowsY = listOf(0.8559), columnGroup = 0),
                    Cell("D | Referral (ATFC) | 6-11m | Females", rowsY = listOf(0.8559), columnGroup = 1),
                    Cell("D | Referral (ATFC) | 12-59m | Males", rowsY = listOf(0.89509), columnGroup = 0),
                    Cell("D | Referral (ATFC) | 12-59m | Females", rowsY = listOf(0.89509), columnGroup = 1),
                ),
        )

    val SECTIONS = listOf(SECTION_B, SECTION_C, SECTION_D)
}
