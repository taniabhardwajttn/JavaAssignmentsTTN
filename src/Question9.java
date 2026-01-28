// Custom exception without stack trace
class NoStackTraceException extends Exception {

    public NoStackTraceException(String message) {
        super(message);
    }

    // Disable stack trace generation
    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}

// Main class to test the exception
public class Question9 {

    public static void main(String[] args) {

        try {
            throw new NoStackTraceException("This is a custom exception with NO stack trace");
        } catch (NoStackTraceException e) {
            System.out.println("Exception caught:");
            System.out.println(e);

            System.out.println("\nCalling printStackTrace():");
            e.printStackTrace();   // Will NOT print stack trace
        }
    }
}
