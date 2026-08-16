package com.nest.stickyperceive.db

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.nest.stickyperceive.model.Note
import kotlinx.coroutines.launch

class NoteViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: NoteRepository

    val notes: LiveData<List<Note>>

    init {

        val dao =
            NoteDatabase.getDatabase(application)
                .noteDao()

        repository = NoteRepository(dao)

        notes = repository.allNotes
    }

    fun insert(note: Note) =
        viewModelScope.launch {
            repository.insert(note)
        }

    fun update(note: Note) =
        viewModelScope.launch {
            repository.update(note)
        }

    fun delete(note: Note) =
        viewModelScope.launch {
            repository.delete(note)
        }
}