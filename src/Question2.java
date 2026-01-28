import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Employee class
class Employee implements Comparable<Employee> {

    private String firstName;
    private String lastName;
    private Double age;
    private Double salary;

    // Constructor
    public Employee(String firstName, String lastName, Double age, Double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.salary = salary;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Double getSalary() {
        return salary;
    }

    // Default sorting: firstName then lastName
    @Override
    public int compareTo(Employee other) {
        int firstNameCompare = this.firstName.compareTo(other.firstName);
        if (firstNameCompare != 0) {
            return firstNameCompare;
        }
        return this.lastName.compareTo(other.lastName);
    }

    // For printing
    @Override
    public String toString() {
        return firstName + " " + lastName + " | Age: " + age + " | Salary: " + salary;
    }
}

// Main class
public class Question2 {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Amit", "Sharma", 30.0, 50000.0));
        employees.add(new Employee("Neha", "Verma", 28.0, 60000.0));
        employees.add(new Employee("Amit", "Kumar", 35.0, 55000.0));
        employees.add(new Employee("Rohit", "Singh", 32.0, 45000.0));

        // Default sorting (first name + last name)
        Collections.sort(employees);
        System.out.println("Sorted by First Name and Last Name:");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Sorting by salary using Comparator
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return e1.getSalary().compareTo(e2.getSalary());
            }
        });

        System.out.println("\nSorted by Salary:");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
