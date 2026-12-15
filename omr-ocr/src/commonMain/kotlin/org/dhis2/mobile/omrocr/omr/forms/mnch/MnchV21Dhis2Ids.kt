package org.dhis2.mobile.omrocr.omr.forms.mnch

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/**
 * The only place for MNCH DHIS2 ids: one line per cell key; another server gets its own id set in [ALL].
 * OmrFormsTest checks every key has exactly one target.
 */
internal object MnchV21Dhis2Ids {
    /** MNCH v2 (data set qxs6tIicsYE). */
    val MNCH =
        Dhis2IdSet(
            name = "MNCH v2",
            dataSetUid = "qxs6tIicsYE",
            targets = MNCH_TARGETS,
        )

    /** Every id set the app knows. The one whose `dataSetUid` matches the opened data set is used. */
    val ALL = listOf(MNCH)
}

/** Cell key of [MnchV21Layout] to the data element and category option combo its count is saved to. */
private val MNCH_TARGETS =
    mapOf(
        // B - Reason for visit  --- Change the Data elemetn x category combo to use the ones actually assigned to the sections, get them from dataset api still but the sections of the dataset specifically.
        // Add a warning label color to the card listing the sections, Also communicate with the technical team about the rendering issue with the dataset's data entry table (dissagregration layouts).
        "B | Immunisation | <1y | Males" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "S2HGdPWo5K6"),
        "B | Immunisation | <1y | Females" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "WkJmAgPXoYg"),
        "B | Immunisation | 1-2y | Males" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "OSXmlDu4dYJ"),
        "B | Immunisation | 1-2y | Females" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "DvQpYED1yEu"),
        "B | Immunisation | 2-5y | Males" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "tYw2vPkedtY"),
        "B | Immunisation | 2-5y | Females" to target(dataElement = "attSkZRqmHI", categoryOptionCombo = "sdAjbD3wV3p"),
        "B | Nutrition | <1y | Males" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "S2HGdPWo5K6"),
        "B | Nutrition | <1y | Females" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "WkJmAgPXoYg"),
        "B | Nutrition | 1-2y | Males" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "OSXmlDu4dYJ"),
        "B | Nutrition | 1-2y | Females" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "DvQpYED1yEu"),
        "B | Nutrition | 2-5y | Males" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "tYw2vPkedtY"),
        "B | Nutrition | 2-5y | Females" to target(dataElement = "fld6VNDJDWy", categoryOptionCombo = "sdAjbD3wV3p"),
        "B | General consultation | <5y | Males" to target(dataElement = "z1JPt0A9Aby", categoryOptionCombo = "T5kV7gPnz3E"),
        "B | General consultation | <5y | Females" to target(dataElement = "z1JPt0A9Aby", categoryOptionCombo = "EVECGolk69G"),
        "B | General consultation | ≥5y | Males" to target(dataElement = "z1JPt0A9Aby", categoryOptionCombo = "VWiDju8f0uS"),
        "B | General consultation | ≥5y | Females" to target(dataElement = "z1JPt0A9Aby", categoryOptionCombo = "Cyt9jmmadwb"),
        "B | ANC/PNC/SRH | <20y" to target(dataElement = "wxRGskuoaxB", categoryOptionCombo = "MwIELdDK0M0"),
        "B | ANC/PNC/SRH | ≥20y" to target(dataElement = "wxRGskuoaxB", categoryOptionCombo = "zZkKMfoFpOA"),
        // C - Maternal health
        "C | ANC visits | #1 ≤12wk | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "EM6WXfJlVke"),
        "C | ANC visits | #1 ≤12wk | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "VXgCsd7t7JA"),
        "C | ANC visits | #1 >12wk | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "PtwyMQyfBYf"),
        "C | ANC visits | #1 >12wk | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "MdpD1lcOJTE"),
        "C | ANC visits | #2 | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "q6nyXYRaseG"),
        "C | ANC visits | #2 | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "o8GQhmix9nn"),
        "C | ANC visits | #3 | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "cjTZjeC6TGf"),
        "C | ANC visits | #3 | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "VEe1TmbvkX0"),
        "C | ANC visits | #4 | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "j6CPLBSKltO"),
        "C | ANC visits | #4 | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "byOqdo3QaBN"),
        "C | ANC visits | 5+ | <20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "qpIMEBqC0VR"),
        "C | ANC visits | 5+ | ≥20y" to target(dataElement = "Fz2uiWUomgA", categoryOptionCombo = "mMIz91YQZ4b"),
        "C | Births (with SBA) | <20y" to target(dataElement = "vSu4W13JIqK", categoryOptionCombo = "ge3qRSVZx7P"),
        "C | Births (with SBA) | ≥20y" to target(dataElement = "vSu4W13JIqK", categoryOptionCombo = "qBvuhQmxoUZ"),
        "C | PNC visits | #1 <48h | <20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "disPDA70nJQ"),
        "C | PNC visits | #1 <48h | ≥20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "ok2p9l7A29s"),
        "C | PNC visits | #1 >48h | <20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "GtvAQNvm6jy"),
        "C | PNC visits | #1 >48h | ≥20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "zvhlHCOhgbu"),
        "C | PNC visits | 2+ | <20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "jTqotzdulNM"),
        "C | PNC visits | 2+ | ≥20y" to target(dataElement = "DR9FffosFWv", categoryOptionCombo = "VyVgMn3zP45"),
        "C | Maternal referrals | <20y" to target(dataElement = "BalST9EaLxN", categoryOptionCombo = "ge3qRSVZx7P"),
        "C | Maternal referrals | ≥20y" to target(dataElement = "BalST9EaLxN", categoryOptionCombo = "qBvuhQmxoUZ"),
        "C | Td-1 | Pregnant women" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "UiK00p741Rv"),
        "C | Td-1 | WCBA" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "EZpJn3c5FPx"),
        "C | Td-2 | Pregnant women" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "F8ffPCWWPY5"),
        "C | Td-2 | WCBA" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "wxNTJL0YMUk"),
        "C | Td-3 | Pregnant women" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "VjoSeX6DQiq"),
        "C | Td-3 | WCBA" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "rP3yrYKy4wH"),
        "C | Td-4 | Pregnant women" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "vY5Ok2pOMSq"),
        "C | Td-4 | WCBA" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "cVoC0EcQnsY"),
        "C | Td-5 | Pregnant women" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "IWrJWr1XaF1"),
        "C | Td-5 | WCBA" to target(dataElement = "RbDSNWUzCDL", categoryOptionCombo = "cjcaBjcGFra"),
        // D - Child health
        "D | Outpatient consultations | First visit | <5y | Males" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "AG9wz5Sb4mW"),
        "D | Outpatient consultations | First visit | <5y | Females" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "Vfa8bDPGZzS"),
        "D | Outpatient consultations | First visit | ≥5y | Males" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "CcL1UwNo9iW"),
        "D | Outpatient consultations | First visit | ≥5y | Females" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "xsAnCP13Uj3"),
        "D | Outpatient consultations | Follow up | <5y | Males" to
            target(
                dataElement = "knRuquXORJc",
                categoryOptionCombo = "wcdVHmgUtVs",
            ),
        "D | Outpatient consultations | Follow up | <5y | Females" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "q3KYMERj7aq"),
        "D | Outpatient consultations | Follow up | ≥5y | Males" to
            target(
                dataElement = "knRuquXORJc",
                categoryOptionCombo = "k4mqVQLqNAu",
            ),
        "D | Outpatient consultations | Follow up | ≥5y | Females" to
            target(dataElement = "knRuquXORJc", categoryOptionCombo = "MfwHSc3Uk0T"),
        "D | Referrals (non-maternal) | <5y | Males" to target(dataElement = "jXZdrW6qcQR", categoryOptionCombo = "BIpWC3fWXs2"),
        "D | Referrals (non-maternal) | <5y | Females" to target(dataElement = "jXZdrW6qcQR", categoryOptionCombo = "V705VJFnWfT"),
        "D | Referrals (non-maternal) | ≥5y | Males" to target(dataElement = "jXZdrW6qcQR", categoryOptionCombo = "pdRf14MZSuv"),
        "D | Referrals (non-maternal) | ≥5y | Females" to target(dataElement = "jXZdrW6qcQR", categoryOptionCombo = "LLEL3hrt6rS"),
        "D | Health education (adults & children) | Males" to target(dataElement = "tEUs2TDdClP", categoryOptionCombo = "OQCa3wX6WgE"),
        "D | Health education (adults & children) | Females" to target(dataElement = "tEUs2TDdClP", categoryOptionCombo = "N8o7vDuolIT"),
        "D | IYCF counselling" to target(dataElement = "lYUrGGy20RO", categoryOptionCombo = "HllvX50cXC0"),
        // E - IDSR & common morbidities
        "E | AEFI | <5y | Males" to target(dataElement = "XvKwoJnXlAA", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | AEFI | <5y | Females" to target(dataElement = "XvKwoJnXlAA", categoryOptionCombo = "V705VJFnWfT"),
        "E | AEFI | >5y | Males" to target(dataElement = "XvKwoJnXlAA", categoryOptionCombo = "pdRf14MZSuv"),
        "E | AEFI | >5y | Females" to target(dataElement = "XvKwoJnXlAA", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Suspected polio (AFP) | <5y | Males" to target(dataElement = "PVpIcTx1scq", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Suspected polio (AFP) | <5y | Females" to target(dataElement = "PVpIcTx1scq", categoryOptionCombo = "V705VJFnWfT"),
        "E | Suspected polio (AFP) | >5y | Males" to target(dataElement = "PVpIcTx1scq", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Suspected polio (AFP) | >5y | Females" to target(dataElement = "PVpIcTx1scq", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | AWD | <5y | Males" to target(dataElement = "G1bWC4kfl1n", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | AWD | <5y | Females" to target(dataElement = "G1bWC4kfl1n", categoryOptionCombo = "V705VJFnWfT"),
        "E | AWD | >5y | Males" to target(dataElement = "G1bWC4kfl1n", categoryOptionCombo = "pdRf14MZSuv"),
        "E | AWD | >5y | Females" to target(dataElement = "G1bWC4kfl1n", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Suspected measles | <5y | Males" to target(dataElement = "VqcDqpgzeFO", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Suspected measles | <5y | Females" to target(dataElement = "VqcDqpgzeFO", categoryOptionCombo = "V705VJFnWfT"),
        "E | Suspected measles | >5y | Males" to target(dataElement = "VqcDqpgzeFO", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Suspected measles | >5y | Females" to target(dataElement = "VqcDqpgzeFO", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Bloody diarrhoea | <5y | Males" to target(dataElement = "TV7N1hwfkSy", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Bloody diarrhoea | <5y | Females" to target(dataElement = "TV7N1hwfkSy", categoryOptionCombo = "V705VJFnWfT"),
        "E | Bloody diarrhoea | >5y | Males" to target(dataElement = "TV7N1hwfkSy", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Bloody diarrhoea | >5y | Females" to target(dataElement = "TV7N1hwfkSy", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Suspected pertussis | <5y | Males" to target(dataElement = "K584HYotv3Q", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Suspected pertussis | <5y | Females" to target(dataElement = "K584HYotv3Q", categoryOptionCombo = "V705VJFnWfT"),
        "E | Suspected pertussis | >5y | Males" to target(dataElement = "K584HYotv3Q", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Suspected pertussis | >5y | Females" to target(dataElement = "K584HYotv3Q", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Confirmed malaria | <5y | Males" to target(dataElement = "j03qRaetTrz", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Confirmed malaria | <5y | Females" to target(dataElement = "j03qRaetTrz", categoryOptionCombo = "V705VJFnWfT"),
        "E | Confirmed malaria | >5y | Males" to target(dataElement = "j03qRaetTrz", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Confirmed malaria | >5y | Females" to target(dataElement = "j03qRaetTrz", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Suspected diphtheria | <5y | Males" to target(dataElement = "MeIQ7yBfnZ3", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Suspected diphtheria | <5y | Females" to target(dataElement = "MeIQ7yBfnZ3", categoryOptionCombo = "V705VJFnWfT"),
        "E | Suspected diphtheria | >5y | Males" to target(dataElement = "MeIQ7yBfnZ3", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Suspected diphtheria | >5y | Females" to target(dataElement = "MeIQ7yBfnZ3", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | URTI | <5y | Males" to target(dataElement = "ZxEAbR2E01K", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | URTI | <5y | Females" to target(dataElement = "ZxEAbR2E01K", categoryOptionCombo = "V705VJFnWfT"),
        "E | URTI | >5y | Males" to target(dataElement = "ZxEAbR2E01K", categoryOptionCombo = "pdRf14MZSuv"),
        "E | URTI | >5y | Females" to target(dataElement = "ZxEAbR2E01K", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | LRTI (suspected pneumonia) | <5y | Males" to target(dataElement = "Y6HeJbXs2Wh", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | LRTI (suspected pneumonia) | <5y | Females" to target(dataElement = "Y6HeJbXs2Wh", categoryOptionCombo = "V705VJFnWfT"),
        "E | LRTI (suspected pneumonia) | >5y | Males" to target(dataElement = "Y6HeJbXs2Wh", categoryOptionCombo = "pdRf14MZSuv"),
        "E | LRTI (suspected pneumonia) | >5y | Females" to target(dataElement = "Y6HeJbXs2Wh", categoryOptionCombo = "LLEL3hrt6rS"),
        "E | Skin disease | <5y | Males" to target(dataElement = "cPMW4ypAMBL", categoryOptionCombo = "BIpWC3fWXs2"),
        "E | Skin disease | <5y | Females" to target(dataElement = "cPMW4ypAMBL", categoryOptionCombo = "V705VJFnWfT"),
        "E | Skin disease | >5y | Males" to target(dataElement = "cPMW4ypAMBL", categoryOptionCombo = "pdRf14MZSuv"),
        "E | Skin disease | >5y | Females" to target(dataElement = "cPMW4ypAMBL", categoryOptionCombo = "LLEL3hrt6rS"),
        // F - Persons treated (Rx)
        "F | Deworming | 12-23m | Males" to target(dataElement = "V0wxySsk8JZ", categoryOptionCombo = "p0QCFd9DxK4"),
        "F | Deworming | 12-23m | Females" to target(dataElement = "V0wxySsk8JZ", categoryOptionCombo = "KgajTZM4sed"),
        "F | Deworming | 24-59m | Males" to target(dataElement = "V0wxySsk8JZ", categoryOptionCombo = "yO4BOJ3ZXwC"),
        "F | Deworming | 24-59m | Females" to target(dataElement = "V0wxySsk8JZ", categoryOptionCombo = "wJQffWIPi6k"),
        "F | Vit. A suppl | 6-11m | Males" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "GSnUMX4pVTf"),
        "F | Vit. A suppl | 6-11m | Females" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "H7r6cHPHEto"),
        "F | Vit. A suppl | 12-23m | Males" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "p0QCFd9DxK4"),
        "F | Vit. A suppl | 12-23m | Females" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "KgajTZM4sed"),
        "F | Vit. A suppl | 24-59m | Males" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "yO4BOJ3ZXwC"),
        "F | Vit. A suppl | 24-59m | Females" to target(dataElement = "qTglmSgDWRh", categoryOptionCombo = "wJQffWIPi6k"),
        "F | Iron+Folate" to target(dataElement = "pt6QfO2KEOH", categoryOptionCombo = "HllvX50cXC0"),
        "F | Multivitamins" to target(dataElement = "cFA6ZuKutek", categoryOptionCombo = "HllvX50cXC0"),
        "F | Zinc/ORS" to target(dataElement = "AVUtgwbcA6M", categoryOptionCombo = "HllvX50cXC0"),
        "F | Al. hydroxide" to target(dataElement = "we91GKVP7Nj", categoryOptionCombo = "HllvX50cXC0"),
        "F | Analgesics" to target(dataElement = "NW4fd6oNafk", categoryOptionCombo = "HllvX50cXC0"),
        "F | Antibiotics" to target(dataElement = "Q1IZtsXBa0q", categoryOptionCombo = "HllvX50cXC0"),
        "F | Nitrofurantoin" to target(dataElement = "reMw0sbzJv6", categoryOptionCombo = "HllvX50cXC0"),
        "F | Antimalarials" to target(dataElement = "ndCXo0NGNil", categoryOptionCombo = "HllvX50cXC0"),
        "F | RDT (for malaria)" to target(dataElement = "CBy957qVv1p", categoryOptionCombo = "HllvX50cXC0"),
    )

private fun target(
    dataElement: String,
    categoryOptionCombo: String,
) = Dhis2Target(dataElementUid = dataElement, categoryOptionComboUid = categoryOptionCombo)
