package uz.m1nex.retrofitdemo.ui.main

import uz.m1nex.retrofitdemo.domain.model.Contact

data class ContactUiState(
    val contacts: List<Contact> = emptyList(),
    val showAddDialog: Boolean = false,
    val showEditDialog: Contact? = null,
    val showDeleteDialog: Contact? = null,
    val nameError: String? = null,
    val surnameError: String? = null,
    val isLoading: Boolean = false
)

sealed interface ContactIntent {
    object LoadContacts : ContactIntent
    object OpenAddDialog : ContactIntent
    object DismissDialog : ContactIntent
    data class AddContact(val name: String, val surname: String) : ContactIntent
    data class EditContact(val id: String, val name: String, val surname: String) : ContactIntent
    data class RequestEdit(val contact: Contact) : ContactIntent
    data class RequestDelete(val contact: Contact) : ContactIntent
    data class ConfirmDelete(val id: String) : ContactIntent
}