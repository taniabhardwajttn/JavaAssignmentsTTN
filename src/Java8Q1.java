// Java 8 Functional Interface & Lambda

// Check if first number is greater than second
@FunctionalInterface
interface GreaterCheck {
    boolean isGreater(int a, int b);
}

// Increment number by 1
@FunctionalInterface
interface Increment {
    int incrementByOne(int a);
}

// Concatenate two strings
@FunctionalInterface
interface Concatenate {
    String concat(String s1, String s2);
}

// Convert string to uppercase
@FunctionalInterface
interface ToUpperCase {
    String convert(String s);
}


public class Java8Q1 {

    public static void main(String[] args) {

        // Lambda to check greater number
        GreaterCheck greaterCheck = (a, b) -> a > b;
        System.out.println("Is 10 greater than 5? " + greaterCheck.isGreater(10, 5));

        // Lambda to increment number
        Increment increment = a -> a + 1;
        System.out.println("Incremented value of 7: " + increment.incrementByOne(7));

        // Lambda to concatenate strings
        Concatenate concatenate = (s1, s2) -> s1 + s2;
        System.out.println("Concatenation: " + concatenate.concat("Hello ", "Tania"));

        // Lambda to convert string to uppercase
        ToUpperCase toUpperCase = s -> s.toUpperCase();
        System.out.println("Uppercase: " + toUpperCase.convert("this is a trainee"));
    }
}
