package com.ttn.bootcamp.jpa_assignment.onetomany.bi;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "author_bi")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorBi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Bidirectional
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<BookBi> books;
}