package com.ttn.bootcamp.jpa_1.repository;

import com.ttn.bootcamp.jpa_1.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    //FIND BY NAME
    List<Employee> findByName(String name);

    //FIND BY NAME LIKE
    List<Employee> findByNameStartingWith(String prefix);

    //WHERE age BETWEEN 28 AND 32
    List<Employee> findByAgeBetween(Integer startAge, Integer endAge);

}
