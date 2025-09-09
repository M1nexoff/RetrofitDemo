package uz.m1nex.retrofitdemo.domain.impl

import uz.m1nex.retrofitdemo.data.remote.api.ApiService
import uz.m1nex.retrofitdemo.data.remote.model.ContactRequest
import uz.m1nex.retrofitdemo.util.safeApiCall
import uz.m1nex.retrofitdemo.domain.ContactRepository
import uz.m1nex.retrofitdemo.domain.mapper.toDomain
import uz.m1nex.retrofitdemo.domain.model.Contact

/**
 * Implementation of [ContactRepository] that uses Retrofit [ApiService]
 * to communicate with a remote REST API.
 *
 * This repository is a **singleton**, meaning you should always obtain it
 * using [getInstance] instead of calling the constructor directly.
 *
 * Example usage:
 * ```
 * val api = RetrofitProvider("https://baseurl/").createApiService()
 * val repository = ContactRepositoryImpl.getInstance(api)
 *
 * // Call inside coroutine
 * val result = repository.getContacts()
 * result.onSuccess { contacts ->
 *     println("Contacts: $contacts")
 * }.onFailure { e ->
 *     println("Error: ${e.message}")
 * }
 * ```
 *
 * ⚡️ Note about [safeApiCall]:
 * Each suspend function is wrapped in `safeApiCall`, a helper that
 * catches exceptions (like network errors or JSON parsing issues)
 * and returns them as `Result.Failure` instead of crashing.
 */
class ContactRepositoryImpl private constructor(
    private val api: ApiService
) : ContactRepository {

    /** Fetch all contacts from the server. */
    override suspend fun getContacts() = safeApiCall {
        api.getContacts().map { it.toDomain() }
    }

    /** Add a new contact on the server. */
    override suspend fun addContact(contact: Contact) = safeApiCall {
        val request = ContactRequest(contact.name, contact.surname)
        api.addContact(request).toDomain()
    }

    /** Update an existing contact on the server by [id]. */
    override suspend fun updateContact(id: String, contact: Contact) = safeApiCall {
        val request = ContactRequest(contact.name, contact.surname)
        api.updateContact(id, request).toDomain()
    }

    /** Delete a contact from the server by [id]. */
    override suspend fun deleteContact(id: String) = safeApiCall {
        api.deleteContact(id)
    }

    companion object {
        @Volatile
        private var instance: ContactRepositoryImpl? = null

        /**
         * Returns the singleton instance of [ContactRepositoryImpl].
         *
         * Ensures that only one repository exists across the app.
         */
        fun getInstance(api: ApiService): ContactRepositoryImpl =
            instance ?: synchronized(this) {
                instance ?: ContactRepositoryImpl(api).also { instance = it }
            }
    }
}
