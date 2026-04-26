package com.example.notasapp.ui.screens.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.round


data class NotesUiState(
    val notes: List<String> = List(5) { "" },
    val error: String? = null
)

class NotesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    fun onNoteChange(index: Int, value: String) {
        // Solo permite números y un punto decimal
        val filteredValue = value.filter { it.isDigit() || it == '.' }
        if (filteredValue.count { it == '.' } > 1) return // Evita múltiples puntos

        _uiState.update { currentState ->
            val newNotes = currentState.notes.toMutableList()
            newNotes[index] = filteredValue
            currentState.copy(notes = newNotes)
        }
    }

    fun onCalculateClicked(onSuccess: (Double) -> Unit) {
        viewModelScope.launch {
            val notesAsDouble = _uiState.value.notes.map { it.toDoubleOrNull() }

            if (notesAsDouble.any { it == null || it < 0 || it > 10 }) { // Validación mejorada
                _uiState.update { it.copy(error = "Ingresa 5 notas válidas (entre 0 y 10)") }
            } else {
                val average = notesAsDouble.filterNotNull().average()
                val rounded = round(average * 100) / 100
                _uiState.update { it.copy(error = null) } // Limpiar error
                onSuccess(rounded) // Llama al callback de éxito con el resultado
            }
        }
    }

    fun clearState() {
        _uiState.value = NotesUiState()
    }
}