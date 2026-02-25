package com.example.lab11

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun InsertScreen(navController: NavHostController, viewModel: StudentViewModel) {
    val contextForToast = LocalContext.current
    var textFieldID by rememberSaveable { mutableStateOf("") }
    var textFieldName by rememberSaveable { mutableStateOf("") }
    var textFieldAge by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf("") }

    val message by viewModel.statusMessage
    val success by viewModel.isSuccess

    LaunchedEffect(key1 = message) {
        if (message.isNotEmpty()) {
            Toast.makeText(contextForToast.applicationContext, message, Toast.LENGTH_SHORT).show()
            val successState = success
            viewModel.resetStatus()
            if (successState) {
                navController.popBackStack()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        Text(text = "Insert New Student", fontSize = 25.sp)

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            value = textFieldID,
            onValueChange = { textFieldID = it },
            label = { Text(text = "Student ID") }
        )

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            value = textFieldName,
            onValueChange = { textFieldName = it },
            label = { Text(text = "Student name") }
        )

        KindRadioGroupUsage(
            selectedGender = gender,
            onGenderSelected = { gender = it }
        )

        val mMaxLength = 2
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            value = textFieldAge,
            onValueChange = {
                if (it.length <= mMaxLength) textFieldAge = it
                else Toast.makeText(
                    contextForToast,
                    "This text field cannot accept more than two digits.",
                    Toast.LENGTH_SHORT
                ).show()
            },
            label = { Text(text = "Student age") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                modifier = Modifier.width(130.dp),
                onClick = {
                    if (textFieldID.isNotEmpty() && textFieldName.isNotEmpty() &&
                        gender.isNotEmpty() && textFieldAge.isNotEmpty()
                    ) {
                        viewModel.insertStudent(
                            Student(
                                textFieldID,
                                textFieldName,
                                gender,
                                textFieldAge.toIntOrNull() ?: 0
                            )
                        )
                    }
                }
            ) {
                Text(text = "Save")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                modifier = Modifier.width(130.dp),
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text(text = "Cancel")
            }
        }
    }
}

@Composable
fun KindRadioGroupUsage(selectedGender: String, onGenderSelected: (String) -> Unit) {
    val kinds = listOf("Male", "Female", "Other")
    Column(
        modifier = Modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Student Gender :", modifier = Modifier.padding(start = 8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            kinds.forEach { kind ->
                Row(
                    Modifier
                        .selectable(
                            selected = (kind == selectedGender),
                            onClick = { onGenderSelected(kind) },
                            role = Role.RadioButton
                        )
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = (kind == selectedGender),
                        onClick = null
                    )
                    Text(
                        text = kind,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    }
}
