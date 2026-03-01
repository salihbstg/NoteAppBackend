package com.example.Note.converter;

import com.example.Note.dtos.NoteDto;
import com.example.Note.entity.Note;
import org.springframework.stereotype.Component;

@Component
public class NoteConverter {
    public Note NoteDtoToNote(NoteDto noteDto){
        Note note = new Note();
        note.setId(noteDto.getId());
        note.setTitle(noteDto.getTitle());
        note.setContent(noteDto.getContent());
        return note;
    }
    public NoteDto NoteToNoteDto(Note note){
        NoteDto noteDto = new NoteDto();
        noteDto.setId(note.getId());
        noteDto.setTitle(note.getTitle());
        noteDto.setContent(note.getContent());
        return noteDto;
    }
}
