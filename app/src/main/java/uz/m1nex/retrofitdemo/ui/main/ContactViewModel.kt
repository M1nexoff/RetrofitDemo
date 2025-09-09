package uz.m1nex.retrofitdemo.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import uz.m1nex.retrofitdemo.domain.ContactRepository
import uz.m1nex.retrofitdemo.domain.model.Contact

class ContactViewModel(
    private val repository: ContactRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ContactUiState())
    val state: StateFlow<ContactUiState> = _state

    init {
        onEvent(ContactIntent.LoadContacts)
    }

    fun onEvent(event: ContactIntent) {
        when (event) {
            is ContactIntent.LoadContacts -> {
                viewModelScope.launch {
                    _state.value = _state.value.copy(isLoading = true)
                    repository.getContacts().onSuccess { contacts ->
                        _state.value = _state.value.copy(
                            contacts = contacts,
                            isLoading = false
                        )
                    }
                }
            }

            ContactIntent.OpenAddDialog -> {
                _state.value = _state.value.copy(
                    showAddDialog = true,
                    nameError = null,
                    surnameError = null
                )
            }

            ContactIntent.DismissDialog -> {
                _state.value = _state.value.copy(
                    showAddDialog = false,
                    showEditDialog = null,
                    showDeleteDialog = null,
                    nameError = null,
                    surnameError = null
                )
            }

            is ContactIntent.AddContact -> {
                val nameError = validateName(event.name)
                val surnameError = validateName(event.surname)
                if (nameError != null || surnameError != null) {
                    _state.value = _state.value.copy(
                        nameError = nameError,
                        surnameError = surnameError
                    )
                    return
                }

                viewModelScope.launch {
                    repository.addContact(Contact("", event.name, event.surname))
                        .onSuccess {
                            onEvent(ContactIntent.LoadContacts)
                            onEvent(ContactIntent.DismissDialog)
                        }
                }
            }

            is ContactIntent.RequestEdit -> {
                _state.value = _state.value.copy(
                    showEditDialog = event.contact,
                    nameError = null,
                    surnameError = null
                )
            }

            is ContactIntent.EditContact -> {
                val nameError = validateName(event.name)
                val surnameError = validateName(event.surname)
                if (nameError != null || surnameError != null) {
                    _state.value = _state.value.copy(
                        nameError = nameError,
                        surnameError = surnameError
                    )
                    return
                }

                viewModelScope.launch {
                    repository.updateContact(event.id, Contact(event.id, event.name, event.surname))
                        .onSuccess {
                            onEvent(ContactIntent.LoadContacts)
                            onEvent(ContactIntent.DismissDialog)
                        }
                }
            }

            is ContactIntent.RequestDelete -> {
                _state.value = _state.value.copy(showDeleteDialog = event.contact)
            }

            is ContactIntent.ConfirmDelete -> {
                viewModelScope.launch {
                    repository.deleteContact(event.id).onSuccess {
                        onEvent(ContactIntent.LoadContacts)
                        onEvent(ContactIntent.DismissDialog)
                    }
                }
            }
        }
    }

    private fun validateName(value: String): String? {
        return when {
            value.length < 2 -> "Too short"
            value.length > 30 -> "Too long"
            else -> null
        }
    }
}
