package com.ttn.bootcamp.jpa_assignment.config;

import com.ttn.bootcamp.jpa_assignment.service.Q3DataService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Q3Runner {

    private final Q3DataService q3DataService;

    public Q3Runner(Q3DataService q3DataService) {
        this.q3DataService = q3DataService;
    }

    @Bean
    CommandLineRunner runQ3InheritanceDemo() {
        return args -> q3DataService.insertQ3Data();   // ✅ proxied transactional call
    }
}
