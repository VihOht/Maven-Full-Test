package com.knowledgtest.app.service;

import com.knowledgtest.app.entity.Note;
import com.knowledgtest.app.repository.NoteRepository;
import com.knowledgtest.app.entity.CreateNoteDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {
  @Autowired
  NoteRepository noteRepository;

  public List<Note> listNotes() {
    return noteRepository.findAllByDeletedFalse();
  }

  public Note getNote(Long id) {
    return noteRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Note not found"));
  }

  public void deleteNote(Long id) {
    Note note = noteRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Note not found"));
    note.setDeleted(true);
    noteRepository.save(note);
  }

  public Note createNote(CreateNoteDTO createNoteDTO) {
    Note note = createNoteDTO.toNote();
    noteRepository.save(note);
    return note;
  }
}
