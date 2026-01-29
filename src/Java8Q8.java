import java.util.Optional;

public class Java8Q8 {

    public static void main(String[] args) {

        // Case1. Optional with a value
        Optional<String> name = Optional.of("Tannu");

        // Check if value is present
        if (name.isPresent()) {
            System.out.println("Name is present: " + name.get());
        }

        // Case2. Optional with null value
        Optional<String> emptyValue = Optional.ofNullable(null);

        // Using orElse() to provide default value
        System.out.println("Value using orElse: " + emptyValue.orElse("Default Value"));

        // Case3. ifPresent()
        name.ifPresent(n -> System.out.println("Value using ifPresent: " + n));

        // Case4. orElseGet()
        String result = emptyValue.orElseGet(() -> "Value from orElseGet");
        System.out.println(result);
    }
}
