package org.dhis2.mobile.omrocr.omr.forms.nutrition

import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target

/**
 * The only place for Nutrition DHIS2 ids: one line per cell key; another server gets its own id set in [ALL].
 * OmrFormsTest checks every key has exactly one target.
 */
internal object NutritionV21Dhis2Ids {
    /** NUTRITION v2 (data set uiDBi6EW77T). */
    val NUTRITION =
        Dhis2IdSet(
            name = "NUTRITION v2",
            dataSetUid = "uiDBi6EW77T",
            targets = NUTRITION_TARGETS,
        )

    /** Every id set the app knows. The one whose `dataSetUid` matches the opened data set is used. */
    val ALL = listOf(NUTRITION)
}

/** Cell key of [NutritionV21Layout] to the data element and category option combo its count is saved to. */
private val NUTRITION_TARGETS =
    mapOf(
        // B - Nutritional assessment
        "B | MUAC >12.5 cm | 6-11m | Boys" to target(dataElement = "cOmIUCUxwZD", categoryOptionCombo = "ASzIKWiXlhL"),
        "B | MUAC >12.5 cm | 6-11m | Girls" to target(dataElement = "cOmIUCUxwZD", categoryOptionCombo = "uo1ZtoTNmF2"),
        "B | MUAC >12.5 cm | 12-59m | Boys" to target(dataElement = "cOmIUCUxwZD", categoryOptionCombo = "tdWlf8Sxbnb"),
        "B | MUAC >12.5 cm | 12-59m | Girls" to target(dataElement = "cOmIUCUxwZD", categoryOptionCombo = "dLgNLr0jPjG"),
        "B | MUAC 11.5-12.5 cm | 6-11m | Boys" to target(dataElement = "BNLvBhW8YrA", categoryOptionCombo = "ASzIKWiXlhL"),
        "B | MUAC 11.5-12.5 cm | 6-11m | Girls" to target(dataElement = "BNLvBhW8YrA", categoryOptionCombo = "uo1ZtoTNmF2"),
        "B | MUAC 11.5-12.5 cm | 12-59m | Boys" to target(dataElement = "BNLvBhW8YrA", categoryOptionCombo = "tdWlf8Sxbnb"),
        "B | MUAC 11.5-12.5 cm | 12-59m | Girls" to target(dataElement = "BNLvBhW8YrA", categoryOptionCombo = "dLgNLr0jPjG"),
        "B | MUAC <11.5 cm | 6-11m | Boys" to target(dataElement = "Z1XIe2y3R91", categoryOptionCombo = "ASzIKWiXlhL"),
        "B | MUAC <11.5 cm | 6-11m | Girls" to target(dataElement = "Z1XIe2y3R91", categoryOptionCombo = "uo1ZtoTNmF2"),
        "B | MUAC <11.5 cm | 12-59m | Boys" to target(dataElement = "Z1XIe2y3R91", categoryOptionCombo = "tdWlf8Sxbnb"),
        "B | MUAC <11.5 cm | 12-59m | Girls" to target(dataElement = "Z1XIe2y3R91", categoryOptionCombo = "dLgNLr0jPjG"),
        "B | Bilateral oedema | <6m | Boys" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "TeCWg5runGN"),
        "B | Bilateral oedema | <6m | Girls" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "WVpjGDThe1O"),
        "B | Bilateral oedema | 6-11m | Boys" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "ZDbcMFDq1fh"),
        "B | Bilateral oedema | 6-11m | Girls" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "k920NYbaJqU"),
        "B | Bilateral oedema | 12-59m | Boys" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "nLBHsOs4YHm"),
        "B | Bilateral oedema | 12-59m | Girls" to target(dataElement = "NvRJhx5NqLq", categoryOptionCombo = "ECvfenbq6ZF"),
        "B | <6m at-risk | Boys" to target(dataElement = "nFJNTGsRMr1", categoryOptionCombo = "OQCa3wX6WgE"),
        "B | <6m at-risk | Girls" to target(dataElement = "nFJNTGsRMr1", categoryOptionCombo = "N8o7vDuolIT"),
        // C - MAM case management
        "C | New admission | 6-11m | Males" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | New admission | 6-11m | Females" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "e99vjrizVz7"),
        "C | New admission | 12-59m | Males" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "I7GH0xCCspq"),
        "C | New admission | 12-59m | Females" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Relapse | 6-11m | Males" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Relapse | 6-11m | Females" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "e99vjrizVz7"),
        "C | Relapse | 12-59m | Males" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Relapse | 12-59m | Females" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Follow-up | 6-11m | Males" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Follow-up | 6-11m | Females" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "e99vjrizVz7"),
        "C | Follow-up | 12-59m | Males" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Follow-up | 12-59m | Females" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Returned defaulter | 6-11m | Males" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Returned defaulter | 6-11m | Females" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "e99vjrizVz7"),
        "C | Returned defaulter | 12-59m | Males" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Returned defaulter | 12-59m | Females" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Cured (Discharged) | 6-11m | Males" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Cured (Discharged) | 6-11m | Females" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "e99vjrizVz7"),
        "C | Cured (Discharged) | 12-59m | Males" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Cured (Discharged) | 12-59m | Females" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Defaulted | 6-11m | Males" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Defaulted | 6-11m | Females" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "e99vjrizVz7"),
        "C | Defaulted | 12-59m | Males" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Defaulted | 12-59m | Females" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Died | 6-11m | Males" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Died | 6-11m | Females" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "e99vjrizVz7"),
        "C | Died | 12-59m | Males" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Died | 12-59m | Females" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Non-responder | 6-11m | Males" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Non-responder | 6-11m | Females" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "e99vjrizVz7"),
        "C | Non-responder | 12-59m | Males" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Non-responder | 12-59m | Females" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Internal transfer (ITFC) | 6-11m | Males" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Internal transfer (ITFC) | 6-11m | Females" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "e99vjrizVz7"),
        "C | Internal transfer (ITFC) | 12-59m | Males" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Internal transfer (ITFC) | 12-59m | Females" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "BXTDcgJKGaX"),
        "C | Referral (ATFC) | 6-11m | Males" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "ojuXaOjbLLw"),
        "C | Referral (ATFC) | 6-11m | Females" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "e99vjrizVz7"),
        "C | Referral (ATFC) | 12-59m | Males" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "I7GH0xCCspq"),
        "C | Referral (ATFC) | 12-59m | Females" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "BXTDcgJKGaX"),
        // D - SAM case management
        "D | New admission | 6-11m | Males" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | New admission | 6-11m | Females" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "HN1RZltho4W"),
        "D | New admission | 12-59m | Males" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | New admission | 12-59m | Females" to target(dataElement = "LpIWCmO8Zm1", categoryOptionCombo = "sfs35ploHoc"),
        "D | Relapse | 6-11m | Males" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Relapse | 6-11m | Females" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "HN1RZltho4W"),
        "D | Relapse | 12-59m | Males" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Relapse | 12-59m | Females" to target(dataElement = "DMQOqCdusy8", categoryOptionCombo = "sfs35ploHoc"),
        "D | Follow-up | 6-11m | Males" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Follow-up | 6-11m | Females" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "HN1RZltho4W"),
        "D | Follow-up | 12-59m | Males" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Follow-up | 12-59m | Females" to target(dataElement = "yQvyr317QeJ", categoryOptionCombo = "sfs35ploHoc"),
        "D | Returned defaulter | 6-11m | Males" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Returned defaulter | 6-11m | Females" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "HN1RZltho4W"),
        "D | Returned defaulter | 12-59m | Males" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Returned defaulter | 12-59m | Females" to target(dataElement = "tpZPePPWUXg", categoryOptionCombo = "sfs35ploHoc"),
        "D | Cured (Discharged) | 6-11m | Males" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Cured (Discharged) | 6-11m | Females" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "HN1RZltho4W"),
        "D | Cured (Discharged) | 12-59m | Males" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Cured (Discharged) | 12-59m | Females" to target(dataElement = "tOcppYaaGYR", categoryOptionCombo = "sfs35ploHoc"),
        "D | Defaulted | 6-11m | Males" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Defaulted | 6-11m | Females" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "HN1RZltho4W"),
        "D | Defaulted | 12-59m | Males" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Defaulted | 12-59m | Females" to target(dataElement = "NxlKJWJsbk6", categoryOptionCombo = "sfs35ploHoc"),
        "D | Died | 6-11m | Males" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Died | 6-11m | Females" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "HN1RZltho4W"),
        "D | Died | 12-59m | Males" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Died | 12-59m | Females" to target(dataElement = "CN09kkq08wW", categoryOptionCombo = "sfs35ploHoc"),
        "D | Non-responder | 6-11m | Males" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Non-responder | 6-11m | Females" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "HN1RZltho4W"),
        "D | Non-responder | 12-59m | Males" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Non-responder | 12-59m | Females" to target(dataElement = "cPzM2r6hbgM", categoryOptionCombo = "sfs35ploHoc"),
        "D | Internal transfer (ITFC) | 6-11m | Males" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Internal transfer (ITFC) | 6-11m | Females" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "HN1RZltho4W"),
        "D | Internal transfer (ITFC) | 12-59m | Males" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Internal transfer (ITFC) | 12-59m | Females" to target(dataElement = "KQ0wKKGAnJA", categoryOptionCombo = "sfs35ploHoc"),
        "D | Referral (ATFC) | 6-11m | Males" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "b5n3n5l3pKj"),
        "D | Referral (ATFC) | 6-11m | Females" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "HN1RZltho4W"),
        "D | Referral (ATFC) | 12-59m | Males" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "Is5K5M5uS1l"),
        "D | Referral (ATFC) | 12-59m | Females" to target(dataElement = "TsUwHeGy8uE", categoryOptionCombo = "sfs35ploHoc"),
    )

private fun target(
    dataElement: String,
    categoryOptionCombo: String,
) = Dhis2Target(dataElementUid = dataElement, categoryOptionComboUid = categoryOptionCombo)
