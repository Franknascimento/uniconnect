package com.uniconnect.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uniconnect.data.model.Note
import com.uniconnect.data.repository.UniConnectRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class NotesViewModel(private val repository: UniConnectRepository = UniConnectRepository()) : ViewModel() {

    private val currentUserId = repository.getCurrentUser().id

    val notes: StateFlow<List<Note>> = repository.notes
        .map { notes ->
            notes.filter { it.userId == currentUserId }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addNote(note: Note) {
        repository.addNote(note)
    }

    // Em um app real, haveria funções para editar e deletar notas.
}
