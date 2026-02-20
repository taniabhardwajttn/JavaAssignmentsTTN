package com.ttn.bootcamp.jpa_assignment.service;

import com.ttn.bootcamp.jpa_assignment.entity.embedded.EmployeeEmbedded;
import com.ttn.bootcamp.jpa_assignment.entity.embedded.Salary;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class Q4DataService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void insertQ4Data() {

        Salary salary = new Salary();
        salary.setBasicSalary(50000.0);
        salary.setBonusSalary(5000.0);
        salary.setTaxAmount(8000.0);
        salary.setSpecialAllowanceSalary(3000.0);

        EmployeeEmbedded emp = new EmployeeEmbedded();
        emp.setFirstName("Amit");
        emp.setLastName("Sharma");
        emp.setAge(28);
        emp.setSalary(salary);

        em.persist(emp);

        System.out.println("Embedded data inserted");
    }
}
