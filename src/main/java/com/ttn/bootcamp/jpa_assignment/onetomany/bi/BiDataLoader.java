package com.ttn.bootcamp.jpa_assignment.onetomany.bi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class BiDataLoader {

    @Bean
    CommandLineRunner loadBiData(AuthorBiRepository repo) {
        return args -> {

            AuthorBi author = new AuthorBi();
            author.setName("Bi Author");

            BookBi b1 = new BookBi();
            b1.setBookName("Java Advanced");
            b1.setAuthor(author);

            BookBi b2 = new BookBi();
            b2.setBookName("Spring Deep Dive");
            b2.setAuthor(author);

            BookBi b3 = new BookBi();
            b3.setBookName("Hibernate Internals");
            b3.setAuthor(author);

            author.setBooks(List.of(b1, b2, b3));

            repo.save(author);
        };
    }
}