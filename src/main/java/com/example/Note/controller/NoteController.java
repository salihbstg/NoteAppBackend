package com.example.Note.controller;

import com.example.Note.dtos.NoteDto;
import com.example.Note.service.NoteService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("note")
@AllArgsConstructor
public class NoteController {
    private final NoteService noteService;

    @GetMapping()
    public ResponseEntity<NoteDto> findById(@RequestParam Long id) {
        return ResponseEntity.ok(noteService.getNoteById(id));
    }
    @GetMapping("/all")
    public ResponseEntity<List<NoteDto>> findAll() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    @PostMapping
    public ResponseEntity<NoteDto> create(@RequestBody NoteDto noteDto) {
        return ResponseEntity.ok(noteService.saveNote(noteDto));
    }

    @DeleteMapping
    public ResponseEntity<String> delete(@RequestParam Long id) {
        return ResponseEntity.ok(noteService.deleteNoteById(id));
    }

    @PutMapping
    public ResponseEntity<NoteDto> update(@RequestBody NoteDto noteDto) {
        return ResponseEntity.ok(noteService.updateNoteById(noteDto));
    }

}
