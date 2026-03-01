package com.example.Note.service;

import com.example.Note.converter.NoteConverter;
import com.example.Note.dtos.NoteDto;
import com.example.Note.entity.Note;
import com.example.Note.repository.NoteRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;
    private final NoteConverter noteConverter;

    //Create
    public NoteDto saveNote(NoteDto noteDto) {
        if (noteDto.getId() != null) {
            throw new RuntimeException("New note cannot already have an ID");
        }
        Note temp = noteRepository.save(noteConverter.NoteDtoToNote(noteDto));
        return noteConverter.NoteToNoteDto(temp);
    }

    //Find
    public List<NoteDto> getAllNotes() {
        List<Note> temp = noteRepository.findAll();
        List<NoteDto> noteDtoList = new ArrayList<>();
        for (Note note : temp) {
            noteDtoList.add(noteConverter.NoteToNoteDto(note));
        }
        return noteDtoList;
    }

    public NoteDto getNoteById(Long id) {
        Optional<Note> temp = noteRepository.findById(id);
        return temp.map(noteConverter::NoteToNoteDto).orElseThrow(() -> new RuntimeException("Note not found"));
    }

    //Delete
    public String deleteNoteById(Long id) {
        noteRepository.deleteById(id);
        return "Note deleted";
    }

    //Update
    public NoteDto updateNoteById(NoteDto noteDto) {
        Optional<Note> temp = noteRepository.findById(noteDto.getId());
        if(temp.isPresent()) {
            Note note = temp.get();
            note.setContent(noteDto.getContent());
            note.setTitle(noteDto.getTitle());
            noteRepository.save(note);
            return noteConverter.NoteToNoteDto(note);
        }
        else
            throw new RuntimeException("Note not found");

    }

}
