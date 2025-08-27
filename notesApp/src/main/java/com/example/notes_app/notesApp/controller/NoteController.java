package com.example.notes_app.notesApp.controller;

import com.example.notes_app.notesApp.model.Note;
import com.example.notes_app.notesApp.model.User;
import com.example.notes_app.notesApp.service.NoteService;
import com.example.notes_app.notesApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;
    private final UserService userService;

    // ✅ Get all notes for the logged-in user
    @GetMapping
    public ResponseEntity<List<Note>> getNotes(Authentication auth) {
        User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(noteService.getNotesByUser(user));
    }

    // ✅ Create a new note
    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note, Authentication auth) {
        User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(noteService.createNote(note, user));
    }

    // ✅ Update note (now passing user correctly)
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id,
                                           @RequestBody Note updatedNote,
                                           Authentication auth) {
        User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(noteService.updateNoteForUser(id, updatedNote, user));
    }

    // ✅ Delete note
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id, Authentication auth) {
        User user = userService.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        noteService.deleteNoteForUser(id, user);
        return ResponseEntity.noContent().build();
    }
}
