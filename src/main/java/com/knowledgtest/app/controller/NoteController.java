package com.knowledgtest.app.controller;

import com.knowledgtest.app.entity.Note;
import com.knowledgtest.app.entity.CreateNoteDTO;
import com.knowledgtest.app.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {
  @Autowired
  NoteService noteService;

  @GetMapping("")
  public List<Note> listNotes() {
    return noteService.listNotes();
  }

  @GetMapping("/{id}")
  public Note getNote(@PathVariable Long id) {
    return noteService.getNote(id);
  }

  @DeleteMapping("/{id}")
  public void deleteNote(@PathVariable Long id) {
    noteService.deleteNote(id);
  }

  @PostMapping("") 
  public Note createNote(@RequestBody CreateNoteDTO createNoteDTO) {
    return noteService.createNote(createNoteDTO);
  }
}
