public class Question8 {
    public static void main(String[] args) {


        // ClassNotFoundException
        try {
            Class.forName("NonExistentClass"); // class does not exist
        } catch (ClassNotFoundException e) {
            System.out.println("Caught ClassNotFoundException: " + e.getMessage());
        }


        // NoClassDefFoundError
        try {
            // Uncomment the class below to compile, comment it to get NoClassDefFoundError
            MissingClass mc = new MissingClass();
            mc.display();
        } catch (NoClassDefFoundError e) {
            System.out.println("Caught NoClassDefFoundError: " + e);
        }
    }
}


// Comment this class to produce NoClassDefFoundError
class MissingClass {
    public void display() {
        System.out.println("Hello from MissingClass!");
    }
}
