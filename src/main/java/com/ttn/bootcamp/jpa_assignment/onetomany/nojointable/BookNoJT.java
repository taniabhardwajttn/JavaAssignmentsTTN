package com.ttn.bootcamp.jpa_assignment.onetomany.nojointable;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_nojt")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookNoJT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookName;

    // Owning side (FK stored here)
    @ManyToOne
    @JoinColumn(name = "author_id")
    private AuthorNoJT author;
}