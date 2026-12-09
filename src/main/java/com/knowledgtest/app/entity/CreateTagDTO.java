package com.knowledgtest.app.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.knowledgtest.app.entity.Tag;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateTagDTO {
  private String title;
  private String description;
  private String color = "#FFFFFF";
  
  public Tag toTag() {
    Tag tag = new Tag();
    tag.setTitle(this.title);
    tag.setDescription(this.description);
    tag.setColor(this.color);
    return tag;
  }
}
