package org.dhis2.mobile.omrocr.domain

/** The server data store namespace holding each form's DHIS2 ids, one key per form. */
const val OMR_ID_STORE_NAMESPACE = "omr-ocr"

/** A form's key in [OMR_ID_STORE_NAMESPACE]: the server's API cuts off a key's last ".x", so dots become dashes. */
fun omrIdStoreKey(formId: String): String = formId.replace('.', '-')

/** Each form's DHIS2 ids as kept on the server, so they can change without a new app. */
fun interface OmrIdStore {
    /** The stored JSON under [key], or null when there is none. */
    suspend fun entry(key: String): String?
}
