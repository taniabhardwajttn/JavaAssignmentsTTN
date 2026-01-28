import java.util.Scanner;
public class Question3 {

    // Method to Calculate area of circle
    static void calculateArea(double radius) {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    // Method to calculate circumference of circle
    static void calculateCircumference(double radius) {
        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference of Circle: " + circumference);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("******* Menu *******");
        System.out.println("1. Calculate Area of Circle");
        System.out.println("2. Calculate Circumference of Circle");
        System.out.println("3. Exit");
        System.out.print("Choose an option (1-3): ");

        int choice = sc.nextInt();

        if (choice == 1 || choice == 2) {
            System.out.print("Enter radius: ");
            double radius = sc.nextDouble();

            switch (choice) {
                case 1:
                    calculateArea(radius);
                    break;

                case 2:
                    calculateCircumference(radius);
                    break;
            }
        } else if (choice == 3) {
            System.out.println("Exiting program...");
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
