package com.ttn.bootcamp.jpa_1.controller;

import com.ttn.bootcamp.jpa_1.entity.Employee;
import com.ttn.bootcamp.jpa_1.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE API
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    //UPDATE API
    @PutMapping
    public Employee updateEmployee(@RequestBody Employee employee) {
        return employeeService.updateEmployee(employee);
    }

    //DELETE API
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Integer id) {
        employeeService.deleteEmployee(id);
    }

    //READ API
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return employeeService.getEmployeeById(id);
    }

    //COUNT API
    @GetMapping("/count")
    public long getEmployeeCount() {
        return employeeService.getEmployeeCount();
    }

    //PAGINATION AND SORTING
    @GetMapping("/page")
    public List<Employee> getEmployeesWithPaginationAndSorting(
            @RequestParam int page,
            @RequestParam int size) {

        return employeeService.getEmployeesWithPaginationAndSorting(page, size);
    }

    //FIND BY NAME
    @GetMapping("/name/{name}")
    public List<Employee> getEmployeesByName(@PathVariable String name) {
        return employeeService.getEmployeesByName(name);
    }

    //FIND BY NAME LIKE A
    @GetMapping("/name/starts-with/{prefix}")
    public List<Employee> getEmployeesStartingWith(@PathVariable String prefix) {
        return employeeService.getEmployeesStartingWith(prefix);
    }

    //AGE BETWEEN
    @GetMapping("/age/between")
    public List<Employee> getEmployeesBetweenAges(
            @RequestParam Integer startAge,
            @RequestParam Integer endAge) {

        return employeeService.getEmployeesBetweenAges(startAge, endAge);
    }







}
