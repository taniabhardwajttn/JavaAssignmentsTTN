package com.ttn.bootcamp.jpa_assignment.config;

import com.ttn.bootcamp.jpa_assignment.entity.Employee;
import com.ttn.bootcamp.jpa_assignment.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(EmployeeRepository employeeRepository) {
        return args -> {
            if (employeeRepository.count() == 0) {
                employeeRepository.save(new Employee(null, "Amit", "Singh", 30000.0, 25));
                employeeRepository.save(new Employee(null, "Neha", "Singh", 60000.0, 32));
                employeeRepository.save(new Employee(null, "Rohit", "Verma", 45000.0, 46));
                employeeRepository.save(new Employee(null, "Pooja", "Sharma", 50000.0, 28));
                employeeRepository.save(new Employee(null, "Karan", "Singh", 35000.0, 29));
                employeeRepository.save(new Employee(null, "Riya", "Mehta", 70000.0, 34));
                employeeRepository.save(new Employee(null, "Arjun", "Singh", 55000.0, 31));
                employeeRepository.save(new Employee(null, "Nitin", "Gupta", 40000.0, 27));
                employeeRepository.save(new Employee(null, "Simran", "Kaur", 48000.0, 26));
                employeeRepository.save(new Employee(null, "Vikas", "Yadav", 52000.0, 41));
                employeeRepository.save(new Employee(null, "Ankit", "Singh", 38000.0, 24));
                employeeRepository.save(new Employee(null, "Priya", "Jain", 65000.0, 36));
                employeeRepository.save(new Employee(null, "Sahil", "Singh", 29000.0, 23));
                employeeRepository.save(new Employee(null, "Deepak", "Mishra", 43000.0, 39));
                employeeRepository.save(new Employee(null, "Nisha", "Singh", 61000.0, 33));
            }
        };
    }
}
