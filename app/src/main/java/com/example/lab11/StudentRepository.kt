package com.example.lab11

import kotlinx.coroutines.flow.Flow

class StudentRepository(private val studentDao: StudentDao) {
    val allStudents: Flow<List<Student>> = studentDao.getAllStudents()

    suspend fun insert(student: Student) = studentDao.insertStudent(student)

    suspend fun update(student: Student) = studentDao.updateStudent(student)

    suspend fun deleteById(id: String) = studentDao.deleteById(studentId = id)

    fun getStudentById(id: String) = studentDao.getStudentById(studentId = id)
}
