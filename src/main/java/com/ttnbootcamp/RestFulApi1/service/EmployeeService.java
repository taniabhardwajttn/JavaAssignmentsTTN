package com.ttnbootcamp.RestFulApi1.service;

import com.ttnbootcamp.RestFulApi1.exception.ResourceNotFoundException;
import com.ttnbootcamp.RestFulApi1.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class EmployeeService {

    // static list
    private List<Employee> list = new ArrayList<>();

    public EmployeeService() {
        list.add(new Employee(1, "Sanyam", 25));
        list.add(new Employee(2, "Krish", 23));
        list.add(new Employee(3, "Tania", 28));
    }
    //getallemployee
    public List<Employee> getAllEmployees() {
        return list;
    }
    //getemployeebyid
    public Employee findById(int id) {
        for (Employee e : list) {
            if (e.getId() == id) {
                return e;
            }
        }
        throw new ResourceNotFoundException("Employee not found with id: " + id);
    }
    //addnewuser
    public Employee addEmployee(Employee employee){
        list.add(employee);
        return employee;
    }

    //deleteuser
    public String deleteById(int id) {
        for (Employee e : list) {
            if (e.getId() == id) {
                list.remove(e);
                return "Employee deleted successfully with id: " + id;
            }
        }
        throw new ResourceNotFoundException("Employee not found with id: " + id);
    }

    //updateuser
    public Employee updateEmployee(int id, Employee updatedEmployee) {
        for (Employee e : list) {
            if (e.getId() == id) {
                e.setName(updatedEmployee.getName());
                e.setAge(updatedEmployee.getAge());
                return e;
            }
        }
        throw new ResourceNotFoundException("Employee not found with id: " + id);
    }


}
