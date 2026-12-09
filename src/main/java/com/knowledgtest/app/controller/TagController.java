package com.knowledgtest.app.controller;

import com.knowledgtest.app.entity.Tag;
import com.knowledgtest.app.entity.CreateTagDTO;
import com.knowledgtest.app.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {
  @Autowired
  TagService tagService;

  @GetMapping("")
  public List<Tag> listTags() {
    return tagService.listTags();
  }

  @GetMapping("/{id}")
  public Tag getTag(@PathVariable Long id) {
    return tagService.getTag(id);
  }

  @DeleteMapping("/{id}")
  public void deleteTag(@PathVariable Long id) {
    tagService.deleteTag(id);
  }

  @PostMapping("") 
  public Tag createTag(@RequestBody CreateTagDTO createTagDTO) {
    return tagService.createTag(createTagDTO);
  }
}
