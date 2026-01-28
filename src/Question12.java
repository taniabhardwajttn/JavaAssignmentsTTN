/*Create a User class with fields: firstname, lastname, age, phonenumber. Write a program which accepts values of user fields
from commandline, create object and append that to a text file. After every user creation the program should prompt:
"Do you want to continue creating users? (Type QUIT to exit)" and keep on accepting values and writing to file until user quits.*/
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// User class
class User {
    private String firstName;
    private String lastName;
    private int age;
    private String phoneNumber;

    // Constructor
    public User(String firstName, String lastName, int age, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    // Convert user object to string for file writing
    @Override
    public String toString() {
        return firstName + "," + lastName + "," + age + "," + phoneNumber;
    }
}

// Main class
public class Question12 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String choice;

        try (FileWriter writer = new FileWriter("users.txt", true)) { // append mode

            while (true) {
                System.out.print("Enter First Name: ");
                String firstName = scanner.nextLine();

                System.out.print("Enter Last Name: ");
                String lastName = scanner.nextLine();

                System.out.print("Enter Age: ");
                int age = Integer.parseInt(scanner.nextLine());

                System.out.print("Enter Phone Number: ");
                String phoneNumber = scanner.nextLine();

                // Create User object
                User user = new User(firstName, lastName, age, phoneNumber);

                // Write user data to file
                writer.write(user.toString() + System.lineSeparator());
                writer.flush();

                System.out.println("User saved successfully.");

                // Ask user to continue or quit
                System.out.print("Do you want to continue creating users? (Type QUIT to exit): ");
                choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("QUIT")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        scanner.close();
        System.out.println("Program terminated.");
    }
}
