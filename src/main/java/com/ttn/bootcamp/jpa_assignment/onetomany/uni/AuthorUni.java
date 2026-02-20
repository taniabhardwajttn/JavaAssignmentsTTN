package com.ttn.bootcamp.jpa_assignment.onetomany.uni;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "author_uni")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorUni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Unidirectional One-to-Many (No additional table)
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "author_id")   // FK in book table
    private List<BookUni> books;
}