package com.ttn.bootcamp.jpa_assignment.onetomany.nojointable;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorNoJTRepository extends JpaRepository<AuthorNoJT, Long> {
}