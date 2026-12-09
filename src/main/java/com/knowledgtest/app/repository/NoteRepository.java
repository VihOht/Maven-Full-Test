package com.knowledgtest.app.repository;

import org.springframework.stereotype.Service;


import com.knowledgtest.app.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NoteRepository extends JpaRepository<Note, Long> {
  List<Note> findAllByDeletedFalse();
  Optional<Note> findByIdAndDeletedFalse(Long id);
}


