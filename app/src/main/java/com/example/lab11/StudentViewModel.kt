package com.example.lab11

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StudentViewModel(private val repository: StudentRepository) : ViewModel() {
    var statusMessage = mutableStateOf("")
    var isSuccess = mutableStateOf(false)

    fun resetStatus() {
        statusMessage.value = ""
        isSuccess.value = false
    }

    private val searchQuery = MutableStateFlow("")

    @OptIn(ExperimentalCoroutinesApi::class)
    val studentList: StateFlow<List<Student>> = searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.allStudents
            } else {
                repository.getStudentById(id = query)
            }
        }
        .stateIn(viewModelScope, started = SharingStarted.Lazily, initialValue = emptyList())

    fun onSearchClick(query: String) {
        searchQuery.value = query
    }

    fun insertStudent(student: Student) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.insert(student)
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Inserted Success!"
                    isSuccess.value = true
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Error: ${e.message}"
                }
            }
        }
    }

    fun updateStudent(student: Student) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.update(student)
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Updated Success!"
                    isSuccess.value = true
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Error: ${e.message}"
                }
            }
        }
    }

    fun deleteStudent(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.deleteById(id)
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Deleted Success!"
                    isSuccess.value = true
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    statusMessage.value = "Error: ${e.message}"
                }
            }
        }
    }
}
