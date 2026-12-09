package com.knowledgtest.app.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.knowledgtest.app.entity.Link;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateLinkDTO {
  private String url;
  private String title;
  private String description;
  private LinkType type;
  
  public Link toLink() {
    Link link = new Link(); 
    link.setUrl(this.url);
    link.setTitle(this.title);
    link.setDescription(this.description);
    link.setType(this.type);
    return link;
  }
}
