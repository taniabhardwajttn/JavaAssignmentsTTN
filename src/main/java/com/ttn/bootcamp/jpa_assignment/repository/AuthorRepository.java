package com.ttn.bootcamp.jpa_assignment.repository;

import com.ttn.bootcamp.jpa_assignment.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}