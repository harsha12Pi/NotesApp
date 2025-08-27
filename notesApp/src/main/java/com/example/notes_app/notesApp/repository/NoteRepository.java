package com.example.notes_app.notesApp.repository;

import com.example.notes_app.notesApp.model.Note;
import com.example.notes_app.notesApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    // ✅ Correct method to get notes by user
    List<Note> findByUser(User user);

    // ✅ (optional) find by title
    List<Note> findByTitle(String title);
}
