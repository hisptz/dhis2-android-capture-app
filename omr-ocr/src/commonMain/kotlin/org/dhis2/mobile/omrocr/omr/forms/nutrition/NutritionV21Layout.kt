package org.dhis2.mobile.omrocr.omr.forms.nutrition

import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.Cell
import org.dhis2.mobile.omrocr.omr.model.FractionBox
import org.dhis2.mobile.omrocr.omr.model.PaperSection

/** Nutrition v2.1 bubble positions (sections B to D) from the 2026-01-29 template PDF; not yet checked on photos. */
internal object NutritionV21Layout {
    val SECTION_B =
        PaperSection(
            id = "B",
            title = "B - MUAC",
            bubbles = BubbleSpec.RI_V21,
            workWidth = 480,
            workHeight = 582,
            aspect = 0.8243,
            columnGroups =
                listOf(
                    listOf(0.04247, 0.09966, 0.15685, 0.21404, 0.27123, 0.3366, 0.39379, 0.45098),
                    listOf(0.54902, 0.60621, 0.6634, 0.72059, 0.77779, 0.84315, 0.90034, 0.95753),
                    listOf(0.15685, 0.21404, 0.27123, 0.3366, 0.39379, 0.45098),
                    listOf(0.54902, 0.60621, 0.6634, 0.72059, 0.77779, 0.84315),
                ),
            titleBox = FractionBox(left = 0.1237, right = 0.3600, top = 0.0265, bottom = 0.0777),
            cells =
                listOf(
                    Cell("B | MUAC >12.5 cm | 6-11m | Boys", rowsY = listOf(0.12399, 0.171), columnGroup = 0),
                    Cell("B | MUAC >12.5 cm | 6-11m | Girls", rowsY = listOf(0.12399, 0.171), columnGroup = 1),
                    Cell("B | MUAC >12.5 cm | 12-59m | Boys", rowsY = listOf(0.22471, 0.27171, 0.31871), columnGroup = 0),
                    Cell("B | MUAC >12.5 cm | 12-59m | Girls", rowsY = listOf(0.22471, 0.27171, 0.31871), columnGroup = 1),
                    Cell("B | MUAC 11.5-12.5 cm | 6-11m | Boys", rowsY = listOf(0.38586), columnGroup = 0),
                    Cell("B | MUAC 11.5-12.5 cm | 6-11m | Girls", rowsY = listOf(0.38586), columnGroup = 1),
                    Cell("B | MUAC 11.5-12.5 cm | 12-59m | Boys", rowsY = listOf(0.43957, 0.48657), columnGroup = 0),
                    Cell("B | MUAC 11.5-12.5 cm | 12-59m | Girls", rowsY = listOf(0.43957, 0.48657), columnGroup = 1),
                    Cell("B | MUAC <11.5 cm | 6-11m | Boys", rowsY = listOf(0.55372), columnGroup = 0),
                    Cell("B | MUAC <11.5 cm | 6-11m | Girls", rowsY = listOf(0.55372), columnGroup = 1),
                    Cell("B | MUAC <11.5 cm | 12-59m | Boys", rowsY = listOf(0.60743, 0.65443), columnGroup = 0),
                    Cell("B | MUAC <11.5 cm | 12-59m | Girls", rowsY = listOf(0.60743, 0.65443), columnGroup = 1),
                    Cell("B | Bilateral oedema | <6m | Boys", rowsY = listOf(0.72158), columnGroup = 0),
                    Cell("B | Bilateral oedema | <6m | Girls", rowsY = listOf(0.72158), columnGroup = 1),
                    Cell("B | Bilateral oedema | 6-11m | Boys", rowsY = listOf(0.77529), columnGroup = 0),
                    Cell("B | Bilateral oedema | 6-11m | Girls", rowsY = listOf(0.77529), columnGroup = 1),
                    Cell("B | Bilateral oedema | 12-59m | Boys", rowsY = listOf(0.82901, 0.87601), columnGroup = 0),
                    Cell("B | Bilateral oedema | 12-59m | Girls", rowsY = listOf(0.82901, 0.87601), columnGroup = 1),
                    Cell("B | <6m at-risk | Boys", rowsY = listOf(0.93644), columnGroup = 2),
                    Cell("B | <6m at-risk | Girls", rowsY = listOf(0.93644), columnGroup = 3),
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
                    listOf(0.04886, 0.11465, 0.18044, 0.24623, 0.31202, 0.37782, 0.44361),
                    listOf(0.55639, 0.62218, 0.68798, 0.75377, 0.81956, 0.88535, 0.95114),
                ),
            titleBox = FractionBox(left = 0.1423, right = 0.4142, top = 0.0220, bottom = 0.0647),
            cells =
                listOf(
                    Cell("C | New admission | 6-11m | Males", rowsY = listOf(0.10321), columnGroup = 0),
                    Cell("C | New admission | 6-11m | Females", rowsY = listOf(0.10321), columnGroup = 1),
                    Cell("C | New admission | 12-59m | Males", rowsY = listOf(0.14233), columnGroup = 0),
                    Cell("C | New admission | 12-59m | Females", rowsY = listOf(0.14233), columnGroup = 1),
                    Cell("C | Relapse | 6-11m | Males", rowsY = listOf(0.18704), columnGroup = 0),
                    Cell("C | Relapse | 6-11m | Females", rowsY = listOf(0.18704), columnGroup = 1),
                    Cell("C | Relapse | 12-59m | Males", rowsY = listOf(0.22616), columnGroup = 0),
                    Cell("C | Relapse | 12-59m | Females", rowsY = listOf(0.22616), columnGroup = 1),
                    Cell("C | Follow-up | 6-11m | Males", rowsY = listOf(0.27087), columnGroup = 0),
                    Cell("C | Follow-up | 6-11m | Females", rowsY = listOf(0.27087), columnGroup = 1),
                    Cell("C | Follow-up | 12-59m | Males", rowsY = listOf(0.30999), columnGroup = 0),
                    Cell("C | Follow-up | 12-59m | Females", rowsY = listOf(0.30999), columnGroup = 1),
                    Cell("C | Returned defaulter | 6-11m | Males", rowsY = listOf(0.35469), columnGroup = 0),
                    Cell("C | Returned defaulter | 6-11m | Females", rowsY = listOf(0.35469), columnGroup = 1),
                    Cell("C | Returned defaulter | 12-59m | Males", rowsY = listOf(0.39382), columnGroup = 0),
                    Cell("C | Returned defaulter | 12-59m | Females", rowsY = listOf(0.39382), columnGroup = 1),
                    Cell("C | Cured (Discharged) | 6-11m | Males", rowsY = listOf(0.43852), columnGroup = 0),
                    Cell("C | Cured (Discharged) | 6-11m | Females", rowsY = listOf(0.43852), columnGroup = 1),
                    Cell("C | Cured (Discharged) | 12-59m | Males", rowsY = listOf(0.47765), columnGroup = 0),
                    Cell("C | Cured (Discharged) | 12-59m | Females", rowsY = listOf(0.47765), columnGroup = 1),
                    Cell("C | Defaulted | 6-11m | Males", rowsY = listOf(0.52235), columnGroup = 0),
                    Cell("C | Defaulted | 6-11m | Females", rowsY = listOf(0.52235), columnGroup = 1),
                    Cell("C | Defaulted | 12-59m | Males", rowsY = listOf(0.56148), columnGroup = 0),
                    Cell("C | Defaulted | 12-59m | Females", rowsY = listOf(0.56148), columnGroup = 1),
                    Cell("C | Died | 6-11m | Males", rowsY = listOf(0.60618), columnGroup = 0),
                    Cell("C | Died | 6-11m | Females", rowsY = listOf(0.60618), columnGroup = 1),
                    Cell("C | Died | 12-59m | Males", rowsY = listOf(0.64531), columnGroup = 0),
                    Cell("C | Died | 12-59m | Females", rowsY = listOf(0.64531), columnGroup = 1),
                    Cell("C | Non-responder | 6-11m | Males", rowsY = listOf(0.69001), columnGroup = 0),
                    Cell("C | Non-responder | 6-11m | Females", rowsY = listOf(0.69001), columnGroup = 1),
                    Cell("C | Non-responder | 12-59m | Males", rowsY = listOf(0.72914), columnGroup = 0),
                    Cell("C | Non-responder | 12-59m | Females", rowsY = listOf(0.72914), columnGroup = 1),
                    Cell("C | Internal transfer (ITFC) | 6-11m | Males", rowsY = listOf(0.77384), columnGroup = 0),
                    Cell("C | Internal transfer (ITFC) | 6-11m | Females", rowsY = listOf(0.77384), columnGroup = 1),
                    Cell("C | Internal transfer (ITFC) | 12-59m | Males", rowsY = listOf(0.81296), columnGroup = 0),
                    Cell("C | Internal transfer (ITFC) | 12-59m | Females", rowsY = listOf(0.81296), columnGroup = 1),
                    Cell("C | Referral (ATFC) | 6-11m | Males", rowsY = listOf(0.85767), columnGroup = 0),
                    Cell("C | Referral (ATFC) | 6-11m | Females", rowsY = listOf(0.85767), columnGroup = 1),
                    Cell("C | Referral (ATFC) | 12-59m | Males", rowsY = listOf(0.89679), columnGroup = 0),
                    Cell("C | Referral (ATFC) | 12-59m | Females", rowsY = listOf(0.89679), columnGroup = 1),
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
                    listOf(0.04886, 0.11465, 0.18044, 0.24623, 0.31202, 0.37782, 0.44361),
                    listOf(0.55639, 0.62219, 0.68798, 0.75377, 0.81956, 0.88535, 0.95115),
                ),
            titleBox = FractionBox(left = 0.1423, right = 0.4142, top = 0.0220, bottom = 0.0647),
            cells =
                listOf(
                    Cell("D | New admission | 6-11m | Males", rowsY = listOf(0.10321), columnGroup = 0),
                    Cell("D | New admission | 6-11m | Females", rowsY = listOf(0.10321), columnGroup = 1),
                    Cell("D | New admission | 12-59m | Males", rowsY = listOf(0.14233), columnGroup = 0),
                    Cell("D | New admission | 12-59m | Females", rowsY = listOf(0.14233), columnGroup = 1),
                    Cell("D | Relapse | 6-11m | Males", rowsY = listOf(0.18704), columnGroup = 0),
                    Cell("D | Relapse | 6-11m | Females", rowsY = listOf(0.18704), columnGroup = 1),
                    Cell("D | Relapse | 12-59m | Males", rowsY = listOf(0.22616), columnGroup = 0),
                    Cell("D | Relapse | 12-59m | Females", rowsY = listOf(0.22616), columnGroup = 1),
                    Cell("D | Follow-up | 6-11m | Males", rowsY = listOf(0.27087), columnGroup = 0),
                    Cell("D | Follow-up | 6-11m | Females", rowsY = listOf(0.27087), columnGroup = 1),
                    Cell("D | Follow-up | 12-59m | Males", rowsY = listOf(0.30999), columnGroup = 0),
                    Cell("D | Follow-up | 12-59m | Females", rowsY = listOf(0.30999), columnGroup = 1),
                    Cell("D | Returned defaulter | 6-11m | Males", rowsY = listOf(0.35469), columnGroup = 0),
                    Cell("D | Returned defaulter | 6-11m | Females", rowsY = listOf(0.35469), columnGroup = 1),
                    Cell("D | Returned defaulter | 12-59m | Males", rowsY = listOf(0.39382), columnGroup = 0),
                    Cell("D | Returned defaulter | 12-59m | Females", rowsY = listOf(0.39382), columnGroup = 1),
                    Cell("D | Cured (Discharged) | 6-11m | Males", rowsY = listOf(0.43852), columnGroup = 0),
                    Cell("D | Cured (Discharged) | 6-11m | Females", rowsY = listOf(0.43852), columnGroup = 1),
                    Cell("D | Cured (Discharged) | 12-59m | Males", rowsY = listOf(0.47765), columnGroup = 0),
                    Cell("D | Cured (Discharged) | 12-59m | Females", rowsY = listOf(0.47765), columnGroup = 1),
                    Cell("D | Defaulted | 6-11m | Males", rowsY = listOf(0.52235), columnGroup = 0),
                    Cell("D | Defaulted | 6-11m | Females", rowsY = listOf(0.52235), columnGroup = 1),
                    Cell("D | Defaulted | 12-59m | Males", rowsY = listOf(0.56148), columnGroup = 0),
                    Cell("D | Defaulted | 12-59m | Females", rowsY = listOf(0.56148), columnGroup = 1),
                    Cell("D | Died | 6-11m | Males", rowsY = listOf(0.60618), columnGroup = 0),
                    Cell("D | Died | 6-11m | Females", rowsY = listOf(0.60618), columnGroup = 1),
                    Cell("D | Died | 12-59m | Males", rowsY = listOf(0.64531), columnGroup = 0),
                    Cell("D | Died | 12-59m | Females", rowsY = listOf(0.64531), columnGroup = 1),
                    Cell("D | Non-responder | 6-11m | Males", rowsY = listOf(0.69001), columnGroup = 0),
                    Cell("D | Non-responder | 6-11m | Females", rowsY = listOf(0.69001), columnGroup = 1),
                    Cell("D | Non-responder | 12-59m | Males", rowsY = listOf(0.72914), columnGroup = 0),
                    Cell("D | Non-responder | 12-59m | Females", rowsY = listOf(0.72914), columnGroup = 1),
                    Cell("D | Internal transfer (ITFC) | 6-11m | Males", rowsY = listOf(0.77384), columnGroup = 0),
                    Cell("D | Internal transfer (ITFC) | 6-11m | Females", rowsY = listOf(0.77384), columnGroup = 1),
                    Cell("D | Internal transfer (ITFC) | 12-59m | Males", rowsY = listOf(0.81296), columnGroup = 0),
                    Cell("D | Internal transfer (ITFC) | 12-59m | Females", rowsY = listOf(0.81296), columnGroup = 1),
                    Cell("D | Referral (ATFC) | 6-11m | Males", rowsY = listOf(0.85767), columnGroup = 0),
                    Cell("D | Referral (ATFC) | 6-11m | Females", rowsY = listOf(0.85767), columnGroup = 1),
                    Cell("D | Referral (ATFC) | 12-59m | Males", rowsY = listOf(0.89679), columnGroup = 0),
                    Cell("D | Referral (ATFC) | 12-59m | Females", rowsY = listOf(0.89679), columnGroup = 1),
                ),
        )

    val SECTIONS = listOf(SECTION_B, SECTION_C, SECTION_D)
}
