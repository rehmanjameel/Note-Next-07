package com.noto.notenest.db

import com.noto.notenest.model.Note

class NoteRepository(
    private val dao: NoteDao
) {

    val allNotes = dao.getAllNotes()

    suspend fun insert(note: Note) {
        dao.insert(note)
    }

    suspend fun update(note: Note) {
        dao.update(note)
    }

    suspend fun delete(note: Note) {
        dao.delete(note)
    }
}