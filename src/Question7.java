public class Question7 {

    public static void main(String[] args) {

        try {
            // Possible ArithmeticException
            int a = 10 / 0;

            // Possible ArrayIndexOutOfBoundsException
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);

        }
        // Multi-catch block
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }
        // Finally block
        finally {
            System.out.println("Finally block executed");
        }
    }
}
