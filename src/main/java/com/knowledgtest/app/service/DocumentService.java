package com.knowledgtest.app.service;

import com.knowledgtest.app.entity.Document;
import com.knowledgtest.app.repository.DocumentRepository;
import com.knowledgtest.app.entity.CreateDocumentDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {
  @Autowired
  DocumentRepository documentRepository;

  public List<Document> listDocuments() {
    return documentRepository.findAllByDeletedFalse();
  }

  public Document getDocument(Long id) {
    return documentRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Document not found"));
  }

  public void deleteDocument(Long id) {
    Document document = documentRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Document not found"));
    document.setDeleted(true);
    documentRepository.save(document);
  }

  public Document createDocument(CreateDocumentDTO createDocumentDTO) {
    Document document = createDocumentDTO.toDocument();
    documentRepository.save(document);
    return document;
  }
}
