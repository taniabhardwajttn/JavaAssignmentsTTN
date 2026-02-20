package com.ttn.bootcamp.jpa_assignment.config;

import com.ttn.bootcamp.jpa_assignment.entity.Address;
import com.ttn.bootcamp.jpa_assignment.entity.Author;
import com.ttn.bootcamp.jpa_assignment.entity.Book;
import com.ttn.bootcamp.jpa_assignment.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(AuthorRepository authorRepository) {
        return args -> {

            //1
            Book book1 = new Book();
            book1.setBookName("Languages");

            Author author1 = new Author();
            author1.setName("Tania Bhardwaj");
            author1.setAddress(new Address("10", "New York", "NY"));
            author1.setSubjects(List.of("Hindi", "Urdu", "English"));
            author1.setBook(book1);

            //2
            Book book2 = new Book();
            book2.setBookName("Learning");

            Author author2 = new Author();
            author2.setName("Kashish Sharma");
            author2.setAddress(new Address("22", "Chicago", "IL"));
            author2.setSubjects(List.of("Social Studies", "Maths", "Sanskrit"));
            author2.setBook(book2);

            //3
            Book book3 = new Book();
            book3.setBookName("Supplementary");

            Author author3 = new Author();
            author3.setName("Mehak Yadav");
            author3.setAddress(new Address("5A", "Boston", "MA"));
            author3.setSubjects(List.of("Science", "GK", "Moral Values"));
            author3.setBook(book3);

            // Save all
            authorRepository.saveAll(List.of(author1, author2, author3));
        };
    }
}