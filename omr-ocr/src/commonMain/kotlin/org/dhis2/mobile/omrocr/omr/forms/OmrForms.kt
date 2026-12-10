package org.dhis2.mobile.omrocr.omr.forms

import org.dhis2.mobile.omrocr.omr.forms.ri.RI_V21_FORM
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.OmrForm

/** A registered form and the id set it uses for one data set. */
internal data class FormForDataSet(
    val form: OmrForm,
    val idSet: Dhis2IdSet,
)

/**
 * Every paper form the app can read. A data set whose uid matches one of these forms' id sets is
 * scanned one printed section at a time, and its counts are saved to the ids of that id set. Any
 * other data set keeps the plain photo flow and reads no values.
 *
 * How to add a form (MNCH, Nutrition, ...), without touching the reader or the scan screen:
 * 1. Create `forms/<form>/` with three files, like `forms/ri/`:
 *    - `<Form>Layout.kt`: one [org.dhis2.mobile.omrocr.omr.model.PaperSection] per printed tally
 *      section, with its bubble positions as fractions of the section crop and its bubble spec;
 *    - `<Form>Dhis2Ids.kt`: one [Dhis2IdSet] per server, one target per cell key;
 *    - `<Form>Form.kt`: the [OmrForm] value.
 * 2. Measure the form on filled sheets and add a golden test with its photos.
 * 3. Add the form to [ALL]. OmrFormsTest then checks its keys and ids, and the phone checks the ids
 *    against the data set before showing its tiles.
 */
internal object OmrForms {
    val ALL: List<OmrForm> = listOf(RI_V21_FORM)

    fun find(
        dataSetUid: String,
        forms: List<OmrForm> = ALL,
    ): FormForDataSet? =
        forms.firstNotNullOfOrNull { form ->
            form.idSets.firstOrNull { it.dataSetUid == dataSetUid }?.let { FormForDataSet(form, it) }
        }
}
