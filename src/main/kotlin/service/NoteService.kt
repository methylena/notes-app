package service

import model.Note

class NoteService {

    private val notes = ArrayList<Note>()
    private var lastId = 0
    private fun getId(): Int = lastId++

    fun addNote(note: Note) {
        note.id = getId()
        notes.add(note)
    }

    fun getNotes(): List<Note> {
        return notes
    }
    fun deleteNote(id: Int): Boolean {
        return notes.removeIf { it.id == id }
    }
    fun readNextBoolean(prompt: String = ""): Boolean {
        print(prompt)
        return when (readlnOrNull()?.lowercase()) {
            "y", "yes", "true" -> true
            else -> false
        }
    }

    fun updateNote(id: Int, updated: Note): Boolean {
        val index = notes.indexOfFirst { it.id == id }
        if (index != -1) {
            notes[index] = updated
            return true
        }
        return false
    }
    fun findNoteById(id: Int): Note? {
        return notes.find { it.id == id }
    }

}
