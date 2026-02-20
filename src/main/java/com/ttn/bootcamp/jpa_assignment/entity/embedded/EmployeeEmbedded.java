package com.ttn.bootcamp.jpa_assignment.entity.embedded;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employee_embedded")
@Data
public class EmployeeEmbedded {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private Integer age;

    @Embedded
    private Salary salary;
}
