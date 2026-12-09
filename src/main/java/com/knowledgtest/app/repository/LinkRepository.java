package com.knowledgtest.app.repository;

import org.springframework.stereotype.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

import com.knowledgtest.app.entity.Link;

public interface LinkRepository extends JpaRepository<Link, Long> {
  List<Link> findAllByDeletedFalse();
  Optional<Link> findByIdAndDeletedFalse(Long id);
}
