package com.ttnbootcamp.RestFulApi1.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Employee {
    private Integer id;

    @NotBlank(message = "Name must not be blank")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    //ctor
    public Employee() {}

    public Employee(Integer id, String name, Integer age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
    //getter setter
    public Integer getId(){ return id; }
    public void setId(Integer id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge(){ return age; }
    public void setAge(Integer age){ this.age = age; }
}
