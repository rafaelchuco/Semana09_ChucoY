package com.example.semana09_chucoy.repository

import com.example.semana09_chucoy.data.dao.InstructorDao
import com.example.semana09_chucoy.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {

    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()
    
    suspend fun delete(instructor: Instructor) {
        dao.delete(instructor)
    }
    
    suspend fun update(instructor: Instructor) {
        dao.update(instructor)
    }
    
    suspend fun deleteAll() {
        dao.deleteAll()
    }
}
