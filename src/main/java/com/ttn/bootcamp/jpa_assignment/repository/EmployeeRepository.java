package com.ttn.bootcamp.jpa_assignment.repository;

import com.ttn.bootcamp.jpa_assignment.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //JPQL
    @Query("SELECT e.firstName, e.lastName FROM Employee e " +
            "WHERE e.salary > (SELECT AVG(e2.salary) FROM Employee e2) " +
            "ORDER BY e.age ASC, e.salary DESC")
    List<Object[]> findAboveAvgSalary();

    // update
    @Query("SELECT AVG(e.salary) FROM Employee e")
    Double findAverageSalary();
    @Modifying
    @Query("UPDATE Employee e SET e.salary = :salary WHERE e.salary < :avgSalary")
    int updateSalaryBelowAvg(@Param("salary") Double salary,
                             @Param("avgSalary") Double avgSalary);

    // delete
    @Query("SELECT MIN(e.salary) FROM Employee e")
    Double findMinSalary();
    @Modifying
    @Query("DELETE FROM Employee e WHERE e.salary = :minSalary")
    int deleteMinSalaryByValue(@Param("minSalary") Double minSalary);

    //native
    @Query(value = "SELECT emp_id, emp_first_name, emp_age FROM employee_table WHERE emp_last_name LIKE %:val", nativeQuery = true)
    List<Object[]> findLastNameEndsWith(@Param("val") String val);

    //native delete
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM employee_table WHERE emp_age > :age", nativeQuery = true)
    int deleteAgeGreaterThan(@Param("age") int age);
}
