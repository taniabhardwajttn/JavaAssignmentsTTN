package com.ttn.bootcamp.jpa_assignment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "author")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Embedded Address
    @Embedded
    private Address address;

    // List of subjects
    @ElementCollection
    @CollectionTable(
            name = "author_subjects",
            joinColumns = @JoinColumn(name = "author_id")
    )
    @Column(name = "subject")
    private List<String> subjects;

    // OnetoOne mapping with Book
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "book_id", referencedColumnName = "id")
    private Book book;
}