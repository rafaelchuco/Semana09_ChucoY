package com.example.semana09_chucoy.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.semana09_chucoy.data.db.AppDatabase
import com.example.semana09_chucoy.data.model.Instructor
import com.example.semana09_chucoy.repository.InstructorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InstructorRepository

    // Estado observable con lista de instructores
    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it } // en este ejemplo no transformamos, pero se puede filtrar/ordenar
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }
    
    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double) {
        viewModelScope.launch {
            val instructor = Instructor(
                apellido = apellido,
                nombre = nombre,
                horasDictadas = horas,
                pagoPorHora = pagoHora
            )
            repository.insert(instructor)
        }
    }
    
    fun deleteInstructor(instructor: Instructor) {
        viewModelScope.launch {
            repository.delete(instructor)
        }
    }
    
    fun updateInstructor(instructor: Instructor) {
        viewModelScope.launch {
            repository.update(instructor)
        }
    }
}
