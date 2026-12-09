package com.knowledgtest.app.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class IndexController {
  @GetMapping("/health")
  public String  healthCheck() {
    return "The api is alright";
  }
}
