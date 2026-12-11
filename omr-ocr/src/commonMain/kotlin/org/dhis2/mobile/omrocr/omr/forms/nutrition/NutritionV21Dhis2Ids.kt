package org.dhis2.mobile.omrocr.omr.forms.nutrition

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/**
 * The only place for Nutrition DHIS2 ids: one line per cell key. Every TODO id is a placeholder to replace,
 * and the form is only used once [NUTRITION]'s dataSetUid matches a real data set.
 */
internal object NutritionV21Dhis2Ids {
    /** Placeholder data set uid until the real one is known. */
    val NUTRITION =
        Dhis2IdSet(
            name = "Nutrition",
            dataSetUid = "TODOdsNutr1",
            targets = NUTRITION_TARGETS,
        )

    /** Every id set the app knows. The one whose `dataSetUid` matches the opened data set is used. */
    val ALL = listOf(NUTRITION)
}

/** Cell key of [NutritionV21Layout] to the data element and category option combo its count is saved to. */
private val NUTRITION_TARGETS =
    mapOf(
        // B - MUAC
        "B | MUAC >12.5 cm | 6-11m | Boys" to target(dataElement = "TODOde00001", categoryOptionCombo = "TODOco00001"),
        "B | MUAC >12.5 cm | 6-11m | Girls" to target(dataElement = "TODOde00002", categoryOptionCombo = "TODOco00002"),
        "B | MUAC >12.5 cm | 12-59m | Boys" to target(dataElement = "TODOde00003", categoryOptionCombo = "TODOco00003"),
        "B | MUAC >12.5 cm | 12-59m | Girls" to target(dataElement = "TODOde00004", categoryOptionCombo = "TODOco00004"),
        "B | MUAC 11.5-12.5 cm | 6-11m | Boys" to target(dataElement = "TODOde00005", categoryOptionCombo = "TODOco00005"),
        "B | MUAC 11.5-12.5 cm | 6-11m | Girls" to target(dataElement = "TODOde00006", categoryOptionCombo = "TODOco00006"),
        "B | MUAC 11.5-12.5 cm | 12-59m | Boys" to target(dataElement = "TODOde00007", categoryOptionCombo = "TODOco00007"),
        "B | MUAC 11.5-12.5 cm | 12-59m | Girls" to target(dataElement = "TODOde00008", categoryOptionCombo = "TODOco00008"),
        "B | MUAC <11.5 cm | 6-11m | Boys" to target(dataElement = "TODOde00009", categoryOptionCombo = "TODOco00009"),
        "B | MUAC <11.5 cm | 6-11m | Girls" to target(dataElement = "TODOde00010", categoryOptionCombo = "TODOco00010"),
        "B | MUAC <11.5 cm | 12-59m | Boys" to target(dataElement = "TODOde00011", categoryOptionCombo = "TODOco00011"),
        "B | MUAC <11.5 cm | 12-59m | Girls" to target(dataElement = "TODOde00012", categoryOptionCombo = "TODOco00012"),
        "B | Bilateral oedema | <6m | Boys" to target(dataElement = "TODOde00013", categoryOptionCombo = "TODOco00013"),
        "B | Bilateral oedema | <6m | Girls" to target(dataElement = "TODOde00014", categoryOptionCombo = "TODOco00014"),
        "B | Bilateral oedema | 6-11m | Boys" to target(dataElement = "TODOde00015", categoryOptionCombo = "TODOco00015"),
        "B | Bilateral oedema | 6-11m | Girls" to target(dataElement = "TODOde00016", categoryOptionCombo = "TODOco00016"),
        "B | Bilateral oedema | 12-59m | Boys" to target(dataElement = "TODOde00017", categoryOptionCombo = "TODOco00017"),
        "B | Bilateral oedema | 12-59m | Girls" to target(dataElement = "TODOde00018", categoryOptionCombo = "TODOco00018"),
        "B | <6m at-risk | Boys" to target(dataElement = "TODOde00019", categoryOptionCombo = "TODOco00019"),
        "B | <6m at-risk | Girls" to target(dataElement = "TODOde00020", categoryOptionCombo = "TODOco00020"),
        // C - MAM case management
        "C | New admission | 6-11m | Males" to target(dataElement = "TODOde00021", categoryOptionCombo = "TODOco00021"),
        "C | New admission | 6-11m | Females" to target(dataElement = "TODOde00022", categoryOptionCombo = "TODOco00022"),
        "C | New admission | 12-59m | Males" to target(dataElement = "TODOde00023", categoryOptionCombo = "TODOco00023"),
        "C | New admission | 12-59m | Females" to target(dataElement = "TODOde00024", categoryOptionCombo = "TODOco00024"),
        "C | Relapse | 6-11m | Males" to target(dataElement = "TODOde00025", categoryOptionCombo = "TODOco00025"),
        "C | Relapse | 6-11m | Females" to target(dataElement = "TODOde00026", categoryOptionCombo = "TODOco00026"),
        "C | Relapse | 12-59m | Males" to target(dataElement = "TODOde00027", categoryOptionCombo = "TODOco00027"),
        "C | Relapse | 12-59m | Females" to target(dataElement = "TODOde00028", categoryOptionCombo = "TODOco00028"),
        "C | Follow-up | 6-11m | Males" to target(dataElement = "TODOde00029", categoryOptionCombo = "TODOco00029"),
        "C | Follow-up | 6-11m | Females" to target(dataElement = "TODOde00030", categoryOptionCombo = "TODOco00030"),
        "C | Follow-up | 12-59m | Males" to target(dataElement = "TODOde00031", categoryOptionCombo = "TODOco00031"),
        "C | Follow-up | 12-59m | Females" to target(dataElement = "TODOde00032", categoryOptionCombo = "TODOco00032"),
        "C | Returned defaulter | 6-11m | Males" to target(dataElement = "TODOde00033", categoryOptionCombo = "TODOco00033"),
        "C | Returned defaulter | 6-11m | Females" to target(dataElement = "TODOde00034", categoryOptionCombo = "TODOco00034"),
        "C | Returned defaulter | 12-59m | Males" to target(dataElement = "TODOde00035", categoryOptionCombo = "TODOco00035"),
        "C | Returned defaulter | 12-59m | Females" to target(dataElement = "TODOde00036", categoryOptionCombo = "TODOco00036"),
        "C | Cured (Discharged) | 6-11m | Males" to target(dataElement = "TODOde00037", categoryOptionCombo = "TODOco00037"),
        "C | Cured (Discharged) | 6-11m | Females" to target(dataElement = "TODOde00038", categoryOptionCombo = "TODOco00038"),
        "C | Cured (Discharged) | 12-59m | Males" to target(dataElement = "TODOde00039", categoryOptionCombo = "TODOco00039"),
        "C | Cured (Discharged) | 12-59m | Females" to target(dataElement = "TODOde00040", categoryOptionCombo = "TODOco00040"),
        "C | Defaulted | 6-11m | Males" to target(dataElement = "TODOde00041", categoryOptionCombo = "TODOco00041"),
        "C | Defaulted | 6-11m | Females" to target(dataElement = "TODOde00042", categoryOptionCombo = "TODOco00042"),
        "C | Defaulted | 12-59m | Males" to target(dataElement = "TODOde00043", categoryOptionCombo = "TODOco00043"),
        "C | Defaulted | 12-59m | Females" to target(dataElement = "TODOde00044", categoryOptionCombo = "TODOco00044"),
        "C | Died | 6-11m | Males" to target(dataElement = "TODOde00045", categoryOptionCombo = "TODOco00045"),
        "C | Died | 6-11m | Females" to target(dataElement = "TODOde00046", categoryOptionCombo = "TODOco00046"),
        "C | Died | 12-59m | Males" to target(dataElement = "TODOde00047", categoryOptionCombo = "TODOco00047"),
        "C | Died | 12-59m | Females" to target(dataElement = "TODOde00048", categoryOptionCombo = "TODOco00048"),
        "C | Non-responder | 6-11m | Males" to target(dataElement = "TODOde00049", categoryOptionCombo = "TODOco00049"),
        "C | Non-responder | 6-11m | Females" to target(dataElement = "TODOde00050", categoryOptionCombo = "TODOco00050"),
        "C | Non-responder | 12-59m | Males" to target(dataElement = "TODOde00051", categoryOptionCombo = "TODOco00051"),
        "C | Non-responder | 12-59m | Females" to target(dataElement = "TODOde00052", categoryOptionCombo = "TODOco00052"),
        "C | Internal transfer (ITFC) | 6-11m | Males" to target(dataElement = "TODOde00053", categoryOptionCombo = "TODOco00053"),
        "C | Internal transfer (ITFC) | 6-11m | Females" to target(dataElement = "TODOde00054", categoryOptionCombo = "TODOco00054"),
        "C | Internal transfer (ITFC) | 12-59m | Males" to target(dataElement = "TODOde00055", categoryOptionCombo = "TODOco00055"),
        "C | Internal transfer (ITFC) | 12-59m | Females" to target(dataElement = "TODOde00056", categoryOptionCombo = "TODOco00056"),
        "C | Referral (ATFC) | 6-11m | Males" to target(dataElement = "TODOde00057", categoryOptionCombo = "TODOco00057"),
        "C | Referral (ATFC) | 6-11m | Females" to target(dataElement = "TODOde00058", categoryOptionCombo = "TODOco00058"),
        "C | Referral (ATFC) | 12-59m | Males" to target(dataElement = "TODOde00059", categoryOptionCombo = "TODOco00059"),
        "C | Referral (ATFC) | 12-59m | Females" to target(dataElement = "TODOde00060", categoryOptionCombo = "TODOco00060"),
        // D - SAM case management
        "D | New admission | 6-11m | Males" to target(dataElement = "TODOde00061", categoryOptionCombo = "TODOco00061"),
        "D | New admission | 6-11m | Females" to target(dataElement = "TODOde00062", categoryOptionCombo = "TODOco00062"),
        "D | New admission | 12-59m | Males" to target(dataElement = "TODOde00063", categoryOptionCombo = "TODOco00063"),
        "D | New admission | 12-59m | Females" to target(dataElement = "TODOde00064", categoryOptionCombo = "TODOco00064"),
        "D | Relapse | 6-11m | Males" to target(dataElement = "TODOde00065", categoryOptionCombo = "TODOco00065"),
        "D | Relapse | 6-11m | Females" to target(dataElement = "TODOde00066", categoryOptionCombo = "TODOco00066"),
        "D | Relapse | 12-59m | Males" to target(dataElement = "TODOde00067", categoryOptionCombo = "TODOco00067"),
        "D | Relapse | 12-59m | Females" to target(dataElement = "TODOde00068", categoryOptionCombo = "TODOco00068"),
        "D | Follow-up | 6-11m | Males" to target(dataElement = "TODOde00069", categoryOptionCombo = "TODOco00069"),
        "D | Follow-up | 6-11m | Females" to target(dataElement = "TODOde00070", categoryOptionCombo = "TODOco00070"),
        "D | Follow-up | 12-59m | Males" to target(dataElement = "TODOde00071", categoryOptionCombo = "TODOco00071"),
        "D | Follow-up | 12-59m | Females" to target(dataElement = "TODOde00072", categoryOptionCombo = "TODOco00072"),
        "D | Returned defaulter | 6-11m | Males" to target(dataElement = "TODOde00073", categoryOptionCombo = "TODOco00073"),
        "D | Returned defaulter | 6-11m | Females" to target(dataElement = "TODOde00074", categoryOptionCombo = "TODOco00074"),
        "D | Returned defaulter | 12-59m | Males" to target(dataElement = "TODOde00075", categoryOptionCombo = "TODOco00075"),
        "D | Returned defaulter | 12-59m | Females" to target(dataElement = "TODOde00076", categoryOptionCombo = "TODOco00076"),
        "D | Cured (Discharged) | 6-11m | Males" to target(dataElement = "TODOde00077", categoryOptionCombo = "TODOco00077"),
        "D | Cured (Discharged) | 6-11m | Females" to target(dataElement = "TODOde00078", categoryOptionCombo = "TODOco00078"),
        "D | Cured (Discharged) | 12-59m | Males" to target(dataElement = "TODOde00079", categoryOptionCombo = "TODOco00079"),
        "D | Cured (Discharged) | 12-59m | Females" to target(dataElement = "TODOde00080", categoryOptionCombo = "TODOco00080"),
        "D | Defaulted | 6-11m | Males" to target(dataElement = "TODOde00081", categoryOptionCombo = "TODOco00081"),
        "D | Defaulted | 6-11m | Females" to target(dataElement = "TODOde00082", categoryOptionCombo = "TODOco00082"),
        "D | Defaulted | 12-59m | Males" to target(dataElement = "TODOde00083", categoryOptionCombo = "TODOco00083"),
        "D | Defaulted | 12-59m | Females" to target(dataElement = "TODOde00084", categoryOptionCombo = "TODOco00084"),
        "D | Died | 6-11m | Males" to target(dataElement = "TODOde00085", categoryOptionCombo = "TODOco00085"),
        "D | Died | 6-11m | Females" to target(dataElement = "TODOde00086", categoryOptionCombo = "TODOco00086"),
        "D | Died | 12-59m | Males" to target(dataElement = "TODOde00087", categoryOptionCombo = "TODOco00087"),
        "D | Died | 12-59m | Females" to target(dataElement = "TODOde00088", categoryOptionCombo = "TODOco00088"),
        "D | Non-responder | 6-11m | Males" to target(dataElement = "TODOde00089", categoryOptionCombo = "TODOco00089"),
        "D | Non-responder | 6-11m | Females" to target(dataElement = "TODOde00090", categoryOptionCombo = "TODOco00090"),
        "D | Non-responder | 12-59m | Males" to target(dataElement = "TODOde00091", categoryOptionCombo = "TODOco00091"),
        "D | Non-responder | 12-59m | Females" to target(dataElement = "TODOde00092", categoryOptionCombo = "TODOco00092"),
        "D | Internal transfer (ITFC) | 6-11m | Males" to target(dataElement = "TODOde00093", categoryOptionCombo = "TODOco00093"),
        "D | Internal transfer (ITFC) | 6-11m | Females" to target(dataElement = "TODOde00094", categoryOptionCombo = "TODOco00094"),
        "D | Internal transfer (ITFC) | 12-59m | Males" to target(dataElement = "TODOde00095", categoryOptionCombo = "TODOco00095"),
        "D | Internal transfer (ITFC) | 12-59m | Females" to target(dataElement = "TODOde00096", categoryOptionCombo = "TODOco00096"),
        "D | Referral (ATFC) | 6-11m | Males" to target(dataElement = "TODOde00097", categoryOptionCombo = "TODOco00097"),
        "D | Referral (ATFC) | 6-11m | Females" to target(dataElement = "TODOde00098", categoryOptionCombo = "TODOco00098"),
        "D | Referral (ATFC) | 12-59m | Males" to target(dataElement = "TODOde00099", categoryOptionCombo = "TODOco00099"),
        "D | Referral (ATFC) | 12-59m | Females" to target(dataElement = "TODOde00100", categoryOptionCombo = "TODOco00100"),
    )

private fun target(
    dataElement: String,
    categoryOptionCombo: String,
) = Dhis2Target(dataElementUid = dataElement, categoryOptionComboUid = categoryOptionCombo)
