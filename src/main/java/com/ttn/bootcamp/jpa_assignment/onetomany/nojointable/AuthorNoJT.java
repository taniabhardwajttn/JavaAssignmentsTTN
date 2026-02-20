package com.ttn.bootcamp.jpa_assignment.onetomany.nojointable;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "author_nojt")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorNoJT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Inverse side
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<BookNoJT> books;
}