// Functional Interface
@FunctionalInterface
interface UserFactory {
    User create(String name, int age);
}


class User {

    String name;
    int age;

    // Constructor
    public User(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("User: " + name + ", Age: " + age);
    }
}


public class Java8Q4 {

    public static void main(String[] args) {

        //Constructor reference
        UserFactory factory = User::new;

        //Object using constructor reference
        User user1 = factory.create("Tania", 23);
        User user2 = factory.create("Rahul", 25);
    }
}
