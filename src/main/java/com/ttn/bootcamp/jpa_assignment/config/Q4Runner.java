package com.ttn.bootcamp.jpa_assignment.config;

import com.ttn.bootcamp.jpa_assignment.service.Q4DataService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Q4Runner {

    private final Q4DataService q4DataService;

    public Q4Runner(Q4DataService q4DataService) {
        this.q4DataService = q4DataService;
    }

    @Bean
    CommandLineRunner runQ4EmbeddedDemo() {
        return args -> q4DataService.insertQ4Data();
    }
}
