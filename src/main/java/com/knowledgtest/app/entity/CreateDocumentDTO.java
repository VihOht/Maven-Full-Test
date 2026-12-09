package com.knowledgtest.app.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.knowledgtest.app.entity.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateDocumentDTO {
  private String title;
  private String description;
  
  public Document toDocument() {
    Document document = new Document();
    document.setTitle(this.title);
    document.setDescription(this.description);
    return document;
  }
}

