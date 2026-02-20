package com.ttn.bootcamp.jpa_assignment.onetomany.nojointable;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class NoJTDataLoader {

    @Bean
    CommandLineRunner loadNoJTData(AuthorNoJTRepository repo) {
        return args -> {

            AuthorNoJT author = new AuthorNoJT();
            author.setName("No JoinTable Author");

            BookNoJT b1 = new BookNoJT();
            b1.setBookName("JPA Basics");
            b1.setAuthor(author);

            BookNoJT b2 = new BookNoJT();
            b2.setBookName("Hibernate Tips");
            b2.setAuthor(author);

            BookNoJT b3 = new BookNoJT();
            b3.setBookName("Spring Data JPA");
            b3.setAuthor(author);

            author.setBooks(List.of(b1, b2, b3));

            repo.save(author);   // cascade saves books
        };
    }
}