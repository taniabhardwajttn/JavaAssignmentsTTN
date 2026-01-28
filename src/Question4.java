import java.util.HashMap;
import java.util.Map;

// Helper class with UNIQUE name (to avoid duplicate class error)
class EmployeeQ4 {

    String name;
    int age;
    String designation;

    EmployeeQ4(String name, int age, String designation) {
        this.name = name;
        this.age = age;
        this.designation = designation;
    }

    // Required when object is used as key in HashMap
    @Override
    public boolean equals(Object obj) {
        EmployeeQ4 e = (EmployeeQ4) obj;
        return name.equals(e.name)
                && age == e.age
                && designation.equals(e.designation);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age + designation.hashCode();
    }
}

// Main class (file name = class name)
public class Question4 {

    public static void main(String[] args) {

        Map<EmployeeQ4, Double> employeeSalaryMap = new HashMap<>();

        EmployeeQ4 e1 = new EmployeeQ4("Amit", 30, "Developer");
        EmployeeQ4 e2 = new EmployeeQ4("Neha", 28, "Tester");

        employeeSalaryMap.put(e1, 60000.0);
        employeeSalaryMap.put(e2, 50000.0);

        for (EmployeeQ4 e : employeeSalaryMap.keySet()) {
            System.out.println(
                    e.name + " | " + e.designation +
                            " | Salary: " + employeeSalaryMap.get(e)
            );
        }
    }
}
