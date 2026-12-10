package org.dhis2.mobile.omrocr.omr.model

/** One printed form: its tally sections and where its counts are saved in DHIS2. */
data class OmrForm(
    val id: String,
    val name: String,
    val sections: List<PaperSection>,
    val idSets: List<Dhis2IdSet>,
)
