package uz.m1nex.retrofitdemo.domain

import uz.m1nex.retrofitdemo.data.remote.model.SuccessResponse
import uz.m1nex.retrofitdemo.domain.model.Contact

interface ContactRepository {
    suspend fun getContacts(): Result<List<Contact>>
    suspend fun addContact(contact: Contact): Result<Contact>
    suspend fun updateContact(id: String, contact: Contact): Result<Contact>
    suspend fun deleteContact(id: String): Result<SuccessResponse>
}
