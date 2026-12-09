package com.knowledgtest.app.service;

import com.knowledgtest.app.entity.Link;
import com.knowledgtest.app.repository.LinkRepository;
import com.knowledgtest.app.entity.CreateLinkDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LinkService {
  @Autowired
  LinkRepository linkRepository;

  public List<Link> listLinks() {
    return linkRepository.findAllByDeletedFalse();
  }

  public Link getLink(Long id) {
    return linkRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Link not found"));
  }

  public void deleteLink(Long id) {
    Link link = linkRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new EntityNotFoundException("Link not found"));
    link.setDeleted(true);
    linkRepository.save(link);
  }

  public Link createLink(CreateLinkDTO createLinkDTO) {
    Link link = createLinkDTO.toLink();
    linkRepository.save(link);
    return link;
  }
}
