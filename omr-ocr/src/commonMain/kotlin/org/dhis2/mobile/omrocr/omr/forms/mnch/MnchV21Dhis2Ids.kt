package org.dhis2.mobile.omrocr.omr.forms.mnch

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/**
 * The only place for MNCH DHIS2 ids: one line per cell key. Every TODO id is a placeholder to replace,
 * and the form is only used once [MNCH]'s dataSetUid matches a real data set.
 */
internal object MnchV21Dhis2Ids {
    /** Placeholder data set uid until the real one is known. */
    val MNCH =
        Dhis2IdSet(
            name = "MNCH",
            dataSetUid = "TODOdsMnch1",
            targets = MNCH_TARGETS,
        )

    /** Every id set the app knows. The one whose `dataSetUid` matches the opened data set is used. */
    val ALL = listOf(MNCH)
}

/** Cell key of [MnchV21Layout] to the data element and category option combo its count is saved to. */
private val MNCH_TARGETS =
    mapOf(
        // B - Reason for visit
        "B | Immunisation | <1y | Males" to target(dataElement = "TODOde00001", categoryOptionCombo = "TODOco00001"),
        "B | Immunisation | <1y | Females" to target(dataElement = "TODOde00002", categoryOptionCombo = "TODOco00002"),
        "B | Immunisation | 1-2y | Males" to target(dataElement = "TODOde00003", categoryOptionCombo = "TODOco00003"),
        "B | Immunisation | 1-2y | Females" to target(dataElement = "TODOde00004", categoryOptionCombo = "TODOco00004"),
        "B | Immunisation | 2-5y | Males" to target(dataElement = "TODOde00005", categoryOptionCombo = "TODOco00005"),
        "B | Immunisation | 2-5y | Females" to target(dataElement = "TODOde00006", categoryOptionCombo = "TODOco00006"),
        "B | Nutrition | <1y | Males" to target(dataElement = "TODOde00007", categoryOptionCombo = "TODOco00007"),
        "B | Nutrition | <1y | Females" to target(dataElement = "TODOde00008", categoryOptionCombo = "TODOco00008"),
        "B | Nutrition | 1-2y | Males" to target(dataElement = "TODOde00009", categoryOptionCombo = "TODOco00009"),
        "B | Nutrition | 1-2y | Females" to target(dataElement = "TODOde00010", categoryOptionCombo = "TODOco00010"),
        "B | Nutrition | 2-5y | Males" to target(dataElement = "TODOde00011", categoryOptionCombo = "TODOco00011"),
        "B | Nutrition | 2-5y | Females" to target(dataElement = "TODOde00012", categoryOptionCombo = "TODOco00012"),
        "B | General consultation | <5y | Males" to target(dataElement = "TODOde00013", categoryOptionCombo = "TODOco00013"),
        "B | General consultation | <5y | Females" to target(dataElement = "TODOde00014", categoryOptionCombo = "TODOco00014"),
        "B | General consultation | ≥5y | Males" to target(dataElement = "TODOde00015", categoryOptionCombo = "TODOco00015"),
        "B | General consultation | ≥5y | Females" to target(dataElement = "TODOde00016", categoryOptionCombo = "TODOco00016"),
        "B | ANC/PNC/SRH | <20y" to target(dataElement = "TODOde00017", categoryOptionCombo = "TODOco00017"),
        "B | ANC/PNC/SRH | ≥20y" to target(dataElement = "TODOde00018", categoryOptionCombo = "TODOco00018"),
        // C - Maternal health
        "C | ANC visits | #1 ≤12wk | <20y" to target(dataElement = "TODOde00019", categoryOptionCombo = "TODOco00019"),
        "C | ANC visits | #1 ≤12wk | ≥20y" to target(dataElement = "TODOde00020", categoryOptionCombo = "TODOco00020"),
        "C | ANC visits | #1 >12wk | <20y" to target(dataElement = "TODOde00021", categoryOptionCombo = "TODOco00021"),
        "C | ANC visits | #1 >12wk | ≥20y" to target(dataElement = "TODOde00022", categoryOptionCombo = "TODOco00022"),
        "C | ANC visits | #2 | <20y" to target(dataElement = "TODOde00023", categoryOptionCombo = "TODOco00023"),
        "C | ANC visits | #2 | ≥20y" to target(dataElement = "TODOde00024", categoryOptionCombo = "TODOco00024"),
        "C | ANC visits | #3 | <20y" to target(dataElement = "TODOde00025", categoryOptionCombo = "TODOco00025"),
        "C | ANC visits | #3 | ≥20y" to target(dataElement = "TODOde00026", categoryOptionCombo = "TODOco00026"),
        "C | ANC visits | #4 | <20y" to target(dataElement = "TODOde00027", categoryOptionCombo = "TODOco00027"),
        "C | ANC visits | #4 | ≥20y" to target(dataElement = "TODOde00028", categoryOptionCombo = "TODOco00028"),
        "C | ANC visits | 5+ | <20y" to target(dataElement = "TODOde00029", categoryOptionCombo = "TODOco00029"),
        "C | ANC visits | 5+ | ≥20y" to target(dataElement = "TODOde00030", categoryOptionCombo = "TODOco00030"),
        "C | Births (with SBA) | <20y" to target(dataElement = "TODOde00031", categoryOptionCombo = "TODOco00031"),
        "C | Births (with SBA) | ≥20y" to target(dataElement = "TODOde00032", categoryOptionCombo = "TODOco00032"),
        "C | PNC visits | #1 <48h | <20y" to target(dataElement = "TODOde00033", categoryOptionCombo = "TODOco00033"),
        "C | PNC visits | #1 <48h | ≥20y" to target(dataElement = "TODOde00034", categoryOptionCombo = "TODOco00034"),
        "C | PNC visits | #1 >48h | <20y" to target(dataElement = "TODOde00035", categoryOptionCombo = "TODOco00035"),
        "C | PNC visits | #1 >48h | ≥20y" to target(dataElement = "TODOde00036", categoryOptionCombo = "TODOco00036"),
        "C | PNC visits | 2+ | <20y" to target(dataElement = "TODOde00037", categoryOptionCombo = "TODOco00037"),
        "C | PNC visits | 2+ | ≥20y" to target(dataElement = "TODOde00038", categoryOptionCombo = "TODOco00038"),
        "C | Maternal referrals | <20y" to target(dataElement = "TODOde00039", categoryOptionCombo = "TODOco00039"),
        "C | Maternal referrals | ≥20y" to target(dataElement = "TODOde00040", categoryOptionCombo = "TODOco00040"),
        "C | Td-1 | Pregnant women" to target(dataElement = "TODOde00041", categoryOptionCombo = "TODOco00041"),
        "C | Td-1 | WCBA" to target(dataElement = "TODOde00042", categoryOptionCombo = "TODOco00042"),
        "C | Td-2 | Pregnant women" to target(dataElement = "TODOde00043", categoryOptionCombo = "TODOco00043"),
        "C | Td-2 | WCBA" to target(dataElement = "TODOde00044", categoryOptionCombo = "TODOco00044"),
        "C | Td-3 | Pregnant women" to target(dataElement = "TODOde00045", categoryOptionCombo = "TODOco00045"),
        "C | Td-3 | WCBA" to target(dataElement = "TODOde00046", categoryOptionCombo = "TODOco00046"),
        "C | Td-4 | Pregnant women" to target(dataElement = "TODOde00047", categoryOptionCombo = "TODOco00047"),
        "C | Td-4 | WCBA" to target(dataElement = "TODOde00048", categoryOptionCombo = "TODOco00048"),
        "C | Td-5 | Pregnant women" to target(dataElement = "TODOde00049", categoryOptionCombo = "TODOco00049"),
        "C | Td-5 | WCBA" to target(dataElement = "TODOde00050", categoryOptionCombo = "TODOco00050"),
        // D - Child health
        "D | Outpatient consultations | First visit | <5y | Males" to
            target(dataElement = "TODOde00051", categoryOptionCombo = "TODOco00051"),
        "D | Outpatient consultations | First visit | <5y | Females" to
            target(dataElement = "TODOde00052", categoryOptionCombo = "TODOco00052"),
        "D | Outpatient consultations | First visit | ≥5y | Males" to
            target(dataElement = "TODOde00053", categoryOptionCombo = "TODOco00053"),
        "D | Outpatient consultations | First visit | ≥5y | Females" to
            target(dataElement = "TODOde00054", categoryOptionCombo = "TODOco00054"),
        "D | Outpatient consultations | Follow up | <5y | Males" to
            target(
                dataElement = "TODOde00055",
                categoryOptionCombo = "TODOco00055",
            ),
        "D | Outpatient consultations | Follow up | <5y | Females" to
            target(dataElement = "TODOde00056", categoryOptionCombo = "TODOco00056"),
        "D | Outpatient consultations | Follow up | ≥5y | Males" to
            target(
                dataElement = "TODOde00057",
                categoryOptionCombo = "TODOco00057",
            ),
        "D | Outpatient consultations | Follow up | ≥5y | Females" to
            target(dataElement = "TODOde00058", categoryOptionCombo = "TODOco00058"),
        "D | Referrals (non-maternal) | <5y | Males" to target(dataElement = "TODOde00059", categoryOptionCombo = "TODOco00059"),
        "D | Referrals (non-maternal) | <5y | Females" to target(dataElement = "TODOde00060", categoryOptionCombo = "TODOco00060"),
        "D | Referrals (non-maternal) | ≥5y | Males" to target(dataElement = "TODOde00061", categoryOptionCombo = "TODOco00061"),
        "D | Referrals (non-maternal) | ≥5y | Females" to target(dataElement = "TODOde00062", categoryOptionCombo = "TODOco00062"),
        "D | Health education (adults & children) | Males" to target(dataElement = "TODOde00063", categoryOptionCombo = "TODOco00063"),
        "D | Health education (adults & children) | Females" to target(dataElement = "TODOde00064", categoryOptionCombo = "TODOco00064"),
        "D | IYCF counselling" to target(dataElement = "TODOde00065", categoryOptionCombo = "TODOco00065"),
        // E - IDSR & common morbidities
        "E | AEFI | <5y | Males" to target(dataElement = "TODOde00066", categoryOptionCombo = "TODOco00066"),
        "E | AEFI | <5y | Females" to target(dataElement = "TODOde00067", categoryOptionCombo = "TODOco00067"),
        "E | AEFI | >5y | Males" to target(dataElement = "TODOde00068", categoryOptionCombo = "TODOco00068"),
        "E | AEFI | >5y | Females" to target(dataElement = "TODOde00069", categoryOptionCombo = "TODOco00069"),
        "E | Suspected polio (AFP) | <5y | Males" to target(dataElement = "TODOde00070", categoryOptionCombo = "TODOco00070"),
        "E | Suspected polio (AFP) | <5y | Females" to target(dataElement = "TODOde00071", categoryOptionCombo = "TODOco00071"),
        "E | Suspected polio (AFP) | >5y | Males" to target(dataElement = "TODOde00072", categoryOptionCombo = "TODOco00072"),
        "E | Suspected polio (AFP) | >5y | Females" to target(dataElement = "TODOde00073", categoryOptionCombo = "TODOco00073"),
        "E | AWD | <5y | Males" to target(dataElement = "TODOde00074", categoryOptionCombo = "TODOco00074"),
        "E | AWD | <5y | Females" to target(dataElement = "TODOde00075", categoryOptionCombo = "TODOco00075"),
        "E | AWD | >5y | Males" to target(dataElement = "TODOde00076", categoryOptionCombo = "TODOco00076"),
        "E | AWD | >5y | Females" to target(dataElement = "TODOde00077", categoryOptionCombo = "TODOco00077"),
        "E | Suspected measles | <5y | Males" to target(dataElement = "TODOde00078", categoryOptionCombo = "TODOco00078"),
        "E | Suspected measles | <5y | Females" to target(dataElement = "TODOde00079", categoryOptionCombo = "TODOco00079"),
        "E | Suspected measles | >5y | Males" to target(dataElement = "TODOde00080", categoryOptionCombo = "TODOco00080"),
        "E | Suspected measles | >5y | Females" to target(dataElement = "TODOde00081", categoryOptionCombo = "TODOco00081"),
        "E | Bloody diarrhoea | <5y | Males" to target(dataElement = "TODOde00082", categoryOptionCombo = "TODOco00082"),
        "E | Bloody diarrhoea | <5y | Females" to target(dataElement = "TODOde00083", categoryOptionCombo = "TODOco00083"),
        "E | Bloody diarrhoea | >5y | Males" to target(dataElement = "TODOde00084", categoryOptionCombo = "TODOco00084"),
        "E | Bloody diarrhoea | >5y | Females" to target(dataElement = "TODOde00085", categoryOptionCombo = "TODOco00085"),
        "E | Suspected pertussis | <5y | Males" to target(dataElement = "TODOde00086", categoryOptionCombo = "TODOco00086"),
        "E | Suspected pertussis | <5y | Females" to target(dataElement = "TODOde00087", categoryOptionCombo = "TODOco00087"),
        "E | Suspected pertussis | >5y | Males" to target(dataElement = "TODOde00088", categoryOptionCombo = "TODOco00088"),
        "E | Suspected pertussis | >5y | Females" to target(dataElement = "TODOde00089", categoryOptionCombo = "TODOco00089"),
        "E | Confirmed malaria | <5y | Males" to target(dataElement = "TODOde00090", categoryOptionCombo = "TODOco00090"),
        "E | Confirmed malaria | <5y | Females" to target(dataElement = "TODOde00091", categoryOptionCombo = "TODOco00091"),
        "E | Confirmed malaria | >5y | Males" to target(dataElement = "TODOde00092", categoryOptionCombo = "TODOco00092"),
        "E | Confirmed malaria | >5y | Females" to target(dataElement = "TODOde00093", categoryOptionCombo = "TODOco00093"),
        "E | Suspected diphtheria | <5y | Males" to target(dataElement = "TODOde00094", categoryOptionCombo = "TODOco00094"),
        "E | Suspected diphtheria | <5y | Females" to target(dataElement = "TODOde00095", categoryOptionCombo = "TODOco00095"),
        "E | Suspected diphtheria | >5y | Males" to target(dataElement = "TODOde00096", categoryOptionCombo = "TODOco00096"),
        "E | Suspected diphtheria | >5y | Females" to target(dataElement = "TODOde00097", categoryOptionCombo = "TODOco00097"),
        "E | URTI | <5y | Males" to target(dataElement = "TODOde00098", categoryOptionCombo = "TODOco00098"),
        "E | URTI | <5y | Females" to target(dataElement = "TODOde00099", categoryOptionCombo = "TODOco00099"),
        "E | URTI | >5y | Males" to target(dataElement = "TODOde00100", categoryOptionCombo = "TODOco00100"),
        "E | URTI | >5y | Females" to target(dataElement = "TODOde00101", categoryOptionCombo = "TODOco00101"),
        "E | LRTI (suspected pneumonia) | <5y | Males" to target(dataElement = "TODOde00102", categoryOptionCombo = "TODOco00102"),
        "E | LRTI (suspected pneumonia) | <5y | Females" to target(dataElement = "TODOde00103", categoryOptionCombo = "TODOco00103"),
        "E | LRTI (suspected pneumonia) | >5y | Males" to target(dataElement = "TODOde00104", categoryOptionCombo = "TODOco00104"),
        "E | LRTI (suspected pneumonia) | >5y | Females" to target(dataElement = "TODOde00105", categoryOptionCombo = "TODOco00105"),
        "E | Skin disease | <5y | Males" to target(dataElement = "TODOde00106", categoryOptionCombo = "TODOco00106"),
        "E | Skin disease | <5y | Females" to target(dataElement = "TODOde00107", categoryOptionCombo = "TODOco00107"),
        "E | Skin disease | >5y | Males" to target(dataElement = "TODOde00108", categoryOptionCombo = "TODOco00108"),
        "E | Skin disease | >5y | Females" to target(dataElement = "TODOde00109", categoryOptionCombo = "TODOco00109"),
        // F - Persons treated (Rx)
        "F | Deworming | 12-23m | Males" to target(dataElement = "TODOde00110", categoryOptionCombo = "TODOco00110"),
        "F | Deworming | 12-23m | Females" to target(dataElement = "TODOde00111", categoryOptionCombo = "TODOco00111"),
        "F | Deworming | 24-59m | Males" to target(dataElement = "TODOde00112", categoryOptionCombo = "TODOco00112"),
        "F | Deworming | 24-59m | Females" to target(dataElement = "TODOde00113", categoryOptionCombo = "TODOco00113"),
        "F | Vit. A suppl | 6-11m | Males" to target(dataElement = "TODOde00114", categoryOptionCombo = "TODOco00114"),
        "F | Vit. A suppl | 6-11m | Females" to target(dataElement = "TODOde00115", categoryOptionCombo = "TODOco00115"),
        "F | Vit. A suppl | 12-23m | Males" to target(dataElement = "TODOde00116", categoryOptionCombo = "TODOco00116"),
        "F | Vit. A suppl | 12-23m | Females" to target(dataElement = "TODOde00117", categoryOptionCombo = "TODOco00117"),
        "F | Vit. A suppl | 24-59m | Males" to target(dataElement = "TODOde00118", categoryOptionCombo = "TODOco00118"),
        "F | Vit. A suppl | 24-59m | Females" to target(dataElement = "TODOde00119", categoryOptionCombo = "TODOco00119"),
        "F | Iron+Folate" to target(dataElement = "TODOde00120", categoryOptionCombo = "TODOco00120"),
        "F | Multivitamins" to target(dataElement = "TODOde00121", categoryOptionCombo = "TODOco00121"),
        "F | Zinc/ORS" to target(dataElement = "TODOde00122", categoryOptionCombo = "TODOco00122"),
        "F | Al. hydroxide" to target(dataElement = "TODOde00123", categoryOptionCombo = "TODOco00123"),
        "F | Analgesics" to target(dataElement = "TODOde00124", categoryOptionCombo = "TODOco00124"),
        "F | Antibiotics" to target(dataElement = "TODOde00125", categoryOptionCombo = "TODOco00125"),
        "F | Nitrofurantoin" to target(dataElement = "TODOde00126", categoryOptionCombo = "TODOco00126"),
        "F | Antimalarials" to target(dataElement = "TODOde00127", categoryOptionCombo = "TODOco00127"),
        "F | RDT (for malaria)" to target(dataElement = "TODOde00128", categoryOptionCombo = "TODOco00128"),
    )

private fun target(
    dataElement: String,
    categoryOptionCombo: String,
) = Dhis2Target(dataElementUid = dataElement, categoryOptionComboUid = categoryOptionCombo)
