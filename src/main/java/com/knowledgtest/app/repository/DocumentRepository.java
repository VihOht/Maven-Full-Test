package com.knowledgtest.app.repository;

import org.springframework.stereotype.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

import com.knowledgtest.app.entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
  List<Document> findAllByDeletedFalse();
  Optional<Document> findByIdAndDeletedFalse(Long id);
}
