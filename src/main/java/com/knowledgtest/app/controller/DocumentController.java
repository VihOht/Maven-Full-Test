package com.knowledgtest.app.controller;

import com.knowledgtest.app.entity.Document;
import com.knowledgtest.app.entity.CreateDocumentDTO;
import com.knowledgtest.app.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {
  @Autowired
  DocumentService documentService;

  @GetMapping("")
  public List<Document> listDocuments() {
    return documentService.listDocuments();
  }

  @GetMapping("/{id}")
  public Document getDocument(@PathVariable Long id) {
    return documentService.getDocument(id);
  }

  @DeleteMapping("/{id}")
  public void deleteDocument(@PathVariable Long id) {
    documentService.deleteDocument(id);
  }

  @PostMapping("") 
  public Document createDocument(@RequestBody CreateDocumentDTO createDocumentDTO) {
    return documentService.createDocument(createDocumentDTO);
  }
}
