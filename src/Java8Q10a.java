import java.time.LocalDate;
import java.util.Scanner;

public class Java8Q10a {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // first date input
        System.out.print("Enter first date (yyyy-mm-dd): ");
        String date1Input = scanner.nextLine();
        LocalDate date1 = LocalDate.parse(date1Input);

        // second date input
        System.out.print("Enter second date (yyyy-mm-dd): ");
        String date2Input = scanner.nextLine();
        LocalDate date2 = LocalDate.parse(date2Input);

        // Compare dates
        if (date1.isBefore(date2)) {
            System.out.println("First date occurs Before second date");
        } else if (date1.isAfter(date2)) {
            System.out.println("First date occurs After second date");
        } else {
            System.out.println("Both dates are Same");
        }

        scanner.close();
    }
}
