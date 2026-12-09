package com.knowledgtest.app.repository;

import org.springframework.stereotype.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

import com.knowledgtest.app.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Long> {
  List<Tag> findAllByDeletedFalse();
  Optional<Tag> findByIdAndDeletedFalse(Long id);
}
