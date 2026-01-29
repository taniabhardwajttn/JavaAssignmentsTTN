import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// Employee class
class Employee {

    String fullName;
    Long salary;
    String city;

    Employee(String fullName, Long salary, String city) {
        this.fullName = fullName;
        this.salary = salary;
        this.city = city;
    }
}

public class Java8Q9 {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Amit Kumar Sharma", 4000L, "Delhi"),
                new Employee("Rohit Verma", 6000L, "Delhi"),
                new Employee("Neha Singh", 3000L, "Delhi"),
                new Employee("Amit Kumar Mishra", 4500L, "Delhi"),
                new Employee("Pooja Gupta", 2000L, "Mumbai")
        );

        // Stream operation
        Set<String> firstNames = employees.stream()
                .filter(e -> e.salary < 5000) // salary < 5000
                .filter(e -> e.city.equalsIgnoreCase("Delhi")) // city Delhi
                .map(e -> e.fullName.split(" ")[0])// extract first name
                .collect(Collectors.toSet()); // unique names

        System.out.println("Unique first names: " + firstNames);
    }
}
