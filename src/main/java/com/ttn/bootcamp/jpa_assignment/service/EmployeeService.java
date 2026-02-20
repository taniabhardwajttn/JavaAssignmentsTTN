package com.ttn.bootcamp.jpa_assignment.service;

import com.ttn.bootcamp.jpa_assignment.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Object[]> getAboveAvgSalary() {
        return employeeRepository.findAboveAvgSalary();
    }

    @Transactional
    public int updateSalary(Double newSalary) {
        Double avgSalary = employeeRepository.findAverageSalary();  // Step 1
        return employeeRepository.updateSalaryBelowAvg(newSalary, avgSalary); // Step 2
    }

    @Transactional
    public int deleteMinSalary() {
        Double minSalary = employeeRepository.findMinSalary();       // Step 1
        return employeeRepository.deleteMinSalaryByValue(minSalary); // Step 2
    }

    public List<Object[]> getLastNameEndsWith(String val) {
        return employeeRepository.findLastNameEndsWith(val);
    }

    @Transactional
    public int deleteAgeGreaterThan(int age) {
        return employeeRepository.deleteAgeGreaterThan(age);
    }
}
