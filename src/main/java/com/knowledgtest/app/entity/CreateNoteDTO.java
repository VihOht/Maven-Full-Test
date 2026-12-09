package com.knowledgtest.app.entity;



import com.knowledgtest.app.entity.Note;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateNoteDTO {
  private String title;
  private String description;

  public Note toNote() {
    Note note = new Note();
    note.setTitle(this.title);
    note.setDescription(this.description);
    return note;
  }
}


