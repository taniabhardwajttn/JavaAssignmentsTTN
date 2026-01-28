//Employee class Contains employee details and related methods
class Employee {

    String firstname;
    String lastname;
    int age;
    String designation;


    //Default constructor
    Employee() {}


    //Parameterized constructor to initialize object using values
    Employee(String firstname, String lastname, int age, String designation) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.designation = designation;
    }


    //Setter methods to update individual fields
    void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    void setLastname(String lastname) {
        this.lastname = lastname;
    }

    void setAge(int age) {
        this.age = age;
    }

    void setDesignation(String designation) {
        this.designation = designation;
    }


    //Overriding toString method to display meaningful employee information
    @Override
    public String toString() {
        return "Employee Details -> Name: " + firstname + " " + lastname +
                ", Age: " + age +
                ", Designation: " + designation;
    }
}
public class Question5 {

    public static void main(String[] args) {

        // Using default constructor
        Employee emp1 = new Employee();
        emp1.setFirstname("Tania");
        emp1.setLastname("Bhardwaj");
        emp1.setAge(23);
        emp1.setDesignation("Trainee");

        // Using parameterized constructor
        Employee emp2 = new Employee("Himanshu", "Sharma", 23, "Developer");

        // Display employee details
        System.out.println(emp1);
        System.out.println(emp2);
    }
}