package com.ttnbootcamp.springboot_assignment;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DbInitializer {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void init() {

        //Employee table
        jdbcTemplate.execute(
                "CREATE TABLE IF NOT EXISTS employee (" +
                        "id INT PRIMARY KEY, " +
                        "name VARCHAR(50), " +
                        "designation VARCHAR(50))"
        );

        //sample records
        jdbcTemplate.update("INSERT INTO employee VALUES (1, 'Rahul', 'Developer')");
        jdbcTemplate.update("INSERT INTO employee VALUES (2, 'Neha', 'Tester')");
        jdbcTemplate.update("INSERT INTO employee VALUES (3, 'Amit', 'Manager')");
    }
}
