import java.util.Scanner;

public class Question2 {

    public static void main(String[] args) {
        //Scanner to take the input
        Scanner sc = new Scanner(System.in);
        String input = "";

        System.out.println("Enter text (type XDONE to stop):");

        //Loop runs continuously until user enters XDONE
        while (!input.equals("XDONE")) {
            input = sc.nextLine();

            // Check termination condition
            if (!input.equals("XDONE")) {
                System.out.println(input);
            }
        }

        sc.close();
    }
}
