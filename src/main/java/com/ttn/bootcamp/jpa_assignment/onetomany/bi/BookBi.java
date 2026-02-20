package com.ttn.bootcamp.jpa_assignment.onetomany.bi;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_bi")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookBi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookName;

    // Owning side (FK here, no join table)
    @ManyToOne
    @JoinColumn(name = "author_id")
    private AuthorBi author;
}