package com.example.semana09_chucoy.data.dao

import androidx.room.*
import com.example.semana09_chucoy.data.model.Instructor
import kotlinx.coroutines.flow.Flow

@Dao
interface InstructorDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(instructor: Instructor): Long
    
    @Query("SELECT * FROM instructor ORDER BY apellido ASC")
    fun getAllInstructors(): Flow<List<Instructor>>
    
    @Update
    suspend fun update(instructor: Instructor)
    
    @Delete
    suspend fun delete(instructor: Instructor)
    
    @Query("DELETE FROM instructor")
    suspend fun deleteAll()
}
