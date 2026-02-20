package com.ttn.bootcamp.jpa_assignment.onetomany.bi;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorBiRepository extends JpaRepository<AuthorBi, Long> {
}