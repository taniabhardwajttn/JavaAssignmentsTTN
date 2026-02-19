package com.ttn.bootcamp.jpa_1.service;

import com.ttn.bootcamp.jpa_1.entity.Employee;
import com.ttn.bootcamp.jpa_1.repository.EmployeeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // CREATE operation
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    //UPDATE operation
    public Employee updateEmployee(Employee e) {

        Employee emp = employeeRepository.findById(e.getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        emp.setName(e.getName());
        emp.setAge(e.getAge());
        emp.setLocation(e.getLocation());

        return employeeRepository.save(emp);
    }

    //DELETE operation
    public void deleteEmployee(Integer id) {

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employeeRepository.delete(emp);
    }

    //READ operation
    //finding all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    //find emp by id
    public Employee getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    //COUNT operation
    public long getEmployeeCount() {
        return employeeRepository.count();
    }

    //PAGINATION and Sorting
    public List<Employee> getEmployeesWithPaginationAndSorting(int page, int size) {

        PageRequest pageRequest = PageRequest.of(
                page,
                size,
                Sort.by("age").ascending()   // sort by age (asc)
        );

        return employeeRepository.findAll(pageRequest).getContent();
    }

    //FIND BY NAME
    public List<Employee> getEmployeesByName(String name) {
        return employeeRepository.findByName(name);
    }

    //FIND BY NAME LIKE
    public List<Employee> getEmployeesStartingWith(String prefix) {
        return employeeRepository.findByNameStartingWith(prefix);
    }

    //AGE BETWEEN
    public List<Employee> getEmployeesBetweenAges(Integer startAge, Integer endAge) {
        return employeeRepository.findByAgeBetween(startAge, endAge);
    }




}
