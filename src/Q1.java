import java.util.Optional;
import java.util.stream.Stream;

public class Q1{
    public static void main(String[] args) {

        Optional<String> optional = Optional.of("Java 9");

        Stream<String> stream = optional.stream();

        stream.forEach(System.out::println);
    }
}
