package uz.m1nex.retrofitdemo.data.remote.model

/**
 * Request body for creating or updating a contact.
 *
 * This model is serialized into JSON and sent in the request body
 * for [ApiService.addContact] or [ApiService.updateContact].
 *
 * Example JSON:
 *  {
 *    "name": "Muhammad",
 *    "surname": "Ali"
 *  }
 *
 * @property name First name of the contact.
 * @property surname Last name (family name) of the contact.
 */
data class ContactRequest(
    val name: String,
    val surname: String
)
