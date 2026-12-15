package org.dhis2.mobile.omrocr.domain

/** The server data store namespace holding each form's DHIS2 ids, one key per form id. */
const val OMR_ID_STORE_NAMESPACE = "omr-ocr"

/** Each form's DHIS2 ids as kept on the server, so they can change without a new app. */
fun interface OmrIdStore {
    /** The stored JSON for [formId], or null when there is none. */
    suspend fun entry(formId: String): String?
}
