// Singleton Design Pattern
class Singleton {

    // Create a private static instance
    private static Singleton instance;

    // Private constructor (prevents object creation)
    private Singleton() {
        System.out.println("Singleton instance created");
    }

    // Public static method to provide global access
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

    // Example method
    public void showMessage() {
        System.out.println("Hello from Singleton class");
    }
}

public class Question15 {

    public static void main(String[] args) {

        // Get Singleton instance
        Singleton obj1 = Singleton.getInstance();
        obj1.showMessage();

        // Try to create another instance
        Singleton obj2 = Singleton.getInstance();
        obj2.showMessage();

        // Check if both references point to same object
        System.out.println("Are both objects same? " + (obj1 == obj2));
    }
}
