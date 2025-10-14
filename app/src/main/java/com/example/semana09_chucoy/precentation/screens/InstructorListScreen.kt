package com.example.semana09_chucoy.precentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.semana09_chucoy.viewmodel.InstructorViewModel
import com.example.semana09_chucoy.data.model.Instructor

@Composable
fun InstructorListScreen(
    viewModel: InstructorViewModel,
    onDelete: (Instructor) -> Unit
) {
    // Convierte el StateFlow del ViewModel en un State de Compose observable
    val instructorsState = viewModel.instructors.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Lista de Instructores",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            // LazyColumn renderiza la lista de instructores de forma eficiente
            LazyColumn {
                items(instructorsState.value) { instructor ->
                    InstructorRow(
                        instructor = instructor,
                        onDelete = { onDelete(instructor) }
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        }
    }
}

@Composable
fun InstructorRow(
    instructor: Instructor,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Columna con la información del instructor
        Column(
            modifier = Modifier.weight(1f)
        ) {
            // Apellido y Nombre
            Text(
                text = "${instructor.apellido}, ${instructor.nombre}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Horas Dictadas
            Text(
                text = "Horas dictadas: ${instructor.horasDictadas}",
                style = MaterialTheme.typography.bodyMedium
            )

            // Pago por Hora
            Text(
                text = "Pago por hora: S/. ${instructor.pagoPorHora}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        
        // Botón de eliminar
        IconButton(
            onClick = onDelete
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Eliminar instructor",
                tint = Color.Red
            )
        }
    }
}
