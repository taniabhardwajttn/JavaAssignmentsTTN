package com.ttn.bootcamp.jpa_assignment.controller;

import com.ttn.bootcamp.jpa_assignment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/above-avg")
    public List<Object[]> aboveAvg() {
        return employeeService.getAboveAvgSalary();
    }

    @PutMapping("/update-salary")
    public String updateSalary(@RequestParam Double salary) {
        return employeeService.updateSalary(salary) + " rows updated";
    }

    @DeleteMapping("/delete-min-salary")
    public String deleteMin() {
        return employeeService.deleteMinSalary() + " rows deleted";
    }

    @GetMapping("/lastname-endswith")
    public List<Object[]> lastName(@RequestParam String val) {
        return employeeService.getLastNameEndsWith(val);
    }

    @DeleteMapping("/delete-age")
    public String deleteAge(@RequestParam int age) {
        return employeeService.deleteAgeGreaterThan(age) + " rows deleted";
    }
}
