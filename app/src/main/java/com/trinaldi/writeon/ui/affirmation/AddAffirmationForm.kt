package com.trinaldi.writeon.ui.affirmation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp

@Composable
fun AddAffirmationForm(
    onSubmit: (String, String?) -> Unit
) {
    var body by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val isFormValid = body.isNotBlank()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "New affirmation")

        OutlinedTextField(
            value = body,
            onValueChange = { body = it },
            label = { Text("Message") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Author (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (!isFormValid || isLoading) return@Button

                isLoading = true
                focusManager.clearFocus()

                onSubmit(body, author.ifBlank { null })
            },
            enabled = isFormValid && !isLoading,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator()
            } else {
                Text("Save")
            }
        }
    }
}