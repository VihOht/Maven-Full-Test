package com.knowledgtest.app.service;

import com.knowledgtest.app.entity.Tag;
import com.knowledgtest.app.repository.TagRepository;
import com.knowledgtest.app.entity.CreateTagDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {
  @Autowired
  TagRepository tagRepository;

  public List<Tag> listTags() {
    return tagRepository.findAllByDeletedFalse();
  }

  public Tag getTag(Long id) {
    return tagRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Tag not found"));
  }

  public void deleteTag(Long id) {
    Tag tag = tagRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Tag not found"));
    tag.setDeleted(true);
    tagRepository.save(tag);
  }

  public Tag createTag(CreateTagDTO createTagDTO) {
    Tag tag = createTagDTO.toTag();
    tagRepository.save(tag);
    return tag;
  }
}
