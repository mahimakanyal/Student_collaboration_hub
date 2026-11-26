package com.sch.studentcollaborationhub.service;

import com.sch.studentcollaborationhub.model.Note;
import com.sch.studentcollaborationhub.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note getNoteById(Long id) {
    return noteRepository.findById(id).orElse(null);
}

}