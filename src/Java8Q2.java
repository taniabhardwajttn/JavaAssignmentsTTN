// Functional Interface
@FunctionalInterface
interface Calculator {
    int operation(int a, int b);
}

// Class containing methods
class MathOperations {

    // Instance method: add
    public int add(int a, int b) {
        return a + b;
    }

    // Instance method: subtract
    public int subtract(int a, int b) {
        return a - b;
    }

    // Static method: multiply
    public static int multiply(int a, int b) {
        return a * b;
    }
}

// Main class
public class Java8Q2 {

    public static void main(String[] args) {

        MathOperations obj = new MathOperations();

        // Instance method reference (add)
        Calculator addRef = obj::add;
        System.out.println("Addition: " + addRef.operation(10, 5));

        // Instance method reference (subtract)
        Calculator subRef = obj::subtract;
        System.out.println("Subtraction: " + subRef.operation(10, 5));

        // Static method reference (multiply)
        Calculator mulRef = MathOperations::multiply;
        System.out.println("Multiplication: " + mulRef.operation(10, 5));
    }
}
