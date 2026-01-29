import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;

public class Java8Q5 {

    public static void main(String[] args) {

        //Consumer: takes input, returns nothing
        Consumer<String> consumer = message ->
                System.out.println("Consumed value: " + message);
        consumer.accept("Hi TTN employee");

        //Supplier: takes no input, returns value
        Supplier<Integer> supplier = () -> 100;
        System.out.println("Supplied value: " + supplier.get());

        //Predicate: takes input, returns boolean
        Predicate<Integer> predicate = number -> number > 55;
        System.out.println("Is 62 greater than 55? " + predicate.test(62));

        // Function: takes input, returns output
        Function<String, Integer> function = str -> str.length();
        System.out.println("Length of 'Hi Tania': " + function.apply("Hi Tania"));
    }
}
