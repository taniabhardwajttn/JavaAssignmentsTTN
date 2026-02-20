package com.ttn.bootcamp.jpa_assignment.onetomany.uni;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_uni")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookUni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookName;
}