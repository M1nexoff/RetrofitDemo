package uz.m1nex.retrofitdemo.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import uz.m1nex.retrofitdemo.ui.components.ConfirmDeleteDialog
import uz.m1nex.retrofitdemo.ui.components.ContactDialog
import uz.m1nex.retrofitdemo.ui.components.ContactItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(
    state: ContactUiState,
    onEvent: (ContactIntent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contacts") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { onEvent(ContactIntent.OpenAddDialog) }) {
                Text("+")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }

                state.contacts.isEmpty() -> {
                    Text(
                        text = "No contacts yet.\nTap + to add one!",
                        modifier = Modifier.align(Alignment.Center),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.contacts) { contact ->
                            ContactItem(
                                contact = contact,
                                onEdit = { onEvent(ContactIntent.RequestEdit(contact)) },
                                onDelete = { onEvent(ContactIntent.RequestDelete(contact)) }
                            )
                        }
                    }
                }
            }
        }
    }

    // Dialogs
    if (state.showAddDialog) {
        ContactDialog(
            title = "Add Contact",
            initialName = "",
            initialSurname = "",
            nameError = state.nameError,
            surnameError = state.surnameError,
            onConfirm = { name, surname ->
                onEvent(ContactIntent.AddContact(name, surname))
            },
            onDismiss = { onEvent(ContactIntent.DismissDialog) }
        )
    }

    state.showEditDialog?.let { contact ->
        ContactDialog(
            title = "Edit Contact",
            initialName = contact.name,
            initialSurname = contact.surname,
            nameError = state.nameError,
            surnameError = state.surnameError,
            onConfirm = { name, surname ->
                onEvent(ContactIntent.EditContact(contact.id, name, surname))
            },
            onDismiss = { onEvent(ContactIntent.DismissDialog) }
        )
    }

    state.showDeleteDialog?.let { contact ->
        ConfirmDeleteDialog(
            contact = contact,
            onConfirm = { onEvent(ContactIntent.ConfirmDelete(contact.id)) },
            onDismiss = { onEvent(ContactIntent.DismissDialog) }
        )
    }
}
