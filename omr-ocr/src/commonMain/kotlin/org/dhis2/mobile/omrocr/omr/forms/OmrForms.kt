package org.dhis2.mobile.omrocr.omr.forms

import org.dhis2.mobile.omrocr.omr.forms.mnch.MNCH_V21_FORM
import org.dhis2.mobile.omrocr.omr.forms.nutrition.NUTRITION_V21_FORM
import org.dhis2.mobile.omrocr.omr.forms.ri.RI_V21_FORM
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.OmrForm

/** A registered form and the id set it uses for one data set. */
internal data class FormForDataSet(
    val form: OmrForm,
    val idSet: Dhis2IdSet,
)

/**
 * Every readable paper form, matched to a data set by its id sets' dataSetUid.
 * To add one: copy `forms/ri/` (Layout, Dhis2Ids, Form), add a golden test, and add it to [ALL].
 */
internal object OmrForms {
    val ALL: List<OmrForm> = listOf(RI_V21_FORM, MNCH_V21_FORM, NUTRITION_V21_FORM)

    fun find(
        dataSetUid: String,
        forms: List<OmrForm> = ALL,
    ): FormForDataSet? =
        forms.firstNotNullOfOrNull { form ->
            form.idSets.firstOrNull { it.dataSetUid == dataSetUid }?.let { FormForDataSet(form, it) }
        }
}
