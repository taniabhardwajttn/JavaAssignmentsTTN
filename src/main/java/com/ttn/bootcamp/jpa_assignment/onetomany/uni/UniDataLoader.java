package com.ttn.bootcamp.jpa_assignment.onetomany.uni;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class UniDataLoader {

    @Bean
    CommandLineRunner loadUniData(AuthorUniRepository repo) {
        return args -> {

            AuthorUni author = new AuthorUni();
            author.setName("Uni Author");

            BookUni b1 = new BookUni();
            b1.setBookName("Java");

            BookUni b2 = new BookUni();
            b2.setBookName("Spring");

            BookUni b3 = new BookUni();
            b3.setBookName("Hibernate");

            author.setBooks(List.of(b1, b2, b3));

            repo.save(author);   // cascade will save books too
        };
    }
}