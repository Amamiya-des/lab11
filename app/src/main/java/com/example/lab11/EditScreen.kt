package com.example.lab11

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun EditScreen(navController: NavHostController, viewModel: StudentViewModel) {
    val contextForToast = LocalContext.current
    
    // Get student ID from backstack entry
    val studentId = navController.currentBackStackEntry?.arguments?.getString("studentId") ?: ""
    
    val studentList by viewModel.studentList.collectAsState()
    val student = studentList.find { it.id == studentId }

    var textFieldID by rememberSaveable { mutableStateOf(student?.id ?: "") }
    var textFieldName by rememberSaveable { mutableStateOf(student?.name ?: "") }
    var textFieldAge by rememberSaveable { mutableStateOf(student?.age?.toString() ?: "") }
    var gender by rememberSaveable { mutableStateOf(student?.gender ?: "") }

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
        Text(text = "Edit OR Delete a student", fontSize = 25.sp)

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            value = textFieldID,
            onValueChange = { textFieldID = it },
            label = { Text(text = "Student ID") },
            enabled = false // Usually primary key is not editable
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
                modifier = Modifier.width(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                onClick = {
                    viewModel.deleteStudent(textFieldID)
                }
            ) {
                Text(text = "Delete")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                modifier = Modifier.width(100.dp),
                onClick = {
                    if (textFieldID.isNotEmpty() && textFieldName.isNotEmpty() &&
                        gender.isNotEmpty() && textFieldAge.isNotEmpty()
                    ) {
                        viewModel.updateStudent(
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
                Text(text = "Update")
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                modifier = Modifier.width(100.dp),
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text(text = "Cancel")
            }
        }
    }
}
