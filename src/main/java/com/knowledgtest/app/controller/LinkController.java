package com.knowledgtest.app.controller;

import com.knowledgtest.app.entity.Link;
import com.knowledgtest.app.entity.CreateLinkDTO;
import com.knowledgtest.app.service.LinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/links")
public class LinkController {
  @Autowired
  LinkService linkService;

  @GetMapping("")
  public List<Link> listLinks() {
    return linkService.listLinks();
  }

  @GetMapping("/{id}")
  public Link getLink(@PathVariable Long id) {
    return linkService.getLink(id);
  }

  @DeleteMapping("/{id}")
  public void deleteLink(@PathVariable Long id) {
    linkService.deleteLink(id);
  }

  @PostMapping("") 
  public Link createLink(@RequestBody CreateLinkDTO createLinkDTO) {
    return linkService.createLink(createLinkDTO);
  }
}
