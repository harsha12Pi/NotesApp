package com.example.notes_app.notesApp.service;

import com.example.notes_app.notesApp.model.Note;
import com.example.notes_app.notesApp.model.User;
import com.example.notes_app.notesApp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
    @Autowired
    private NoteRepository noteRepo;

    // ✅ Get notes for a user
    public List<Note> getNotesByUser(User user) {
        return noteRepo.findByUser(user);
    }

    // ✅ Create note for a user
    public Note createNote(Note note, User user) {
        note.setUser(user);
        return noteRepo.save(note);
    }

    // ✅ Update note for a user
    public Note updateNoteForUser(Long id, Note updatedNote, User user) {
        return noteRepo.findById(id).map(note -> {
            if (!note.getUser().equals(user)) {
                throw new RuntimeException("You cannot update someone else’s note");
            }
            note.setTitle(updatedNote.getTitle());
            note.setContent(updatedNote.getContent());
            return noteRepo.save(note);
        }).orElseThrow(() -> new RuntimeException("Note not found with id " + id));
    }

    // ✅ Delete note for a user
    public void deleteNoteForUser(Long id, User user) {
        Note note = noteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id " + id));
        if (!note.getUser().equals(user)) {
            throw new RuntimeException("You cannot delete someone else’s note");
        }
        noteRepo.delete(note);
    }

    // ✅ Optional: find notes by title
    public List<Note> getNotesByTitle(String title) {
        return noteRepo.findByTitle(title);
    }
}
