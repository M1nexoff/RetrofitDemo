package uz.m1nex.retrofitdemo.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import uz.m1nex.retrofitdemo.domain.model.Contact

@Composable
fun ConfirmDeleteDialog(
    contact: Contact,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Delete Contact") },
        text = { Text("Are you sure you want to delete ${contact.name} ${contact.surname}?") },
        confirmButton = {
            TextButton(onClick = {
                onConfirm()
                onDismiss()
            }) {
                Text("Yes")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("No")
            }
        }
    )
}
