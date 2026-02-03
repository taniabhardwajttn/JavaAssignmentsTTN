import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Q3 {

    public static void main(String[] args) {

        // Creating a Stream
        Stream<String> stream = Stream.of("Java", "Spring", "Hibernate");

        // Creating Unmodifiable List from Stream (Java 9)
        List<String> unmodifiableList =
                stream.collect(Collectors.toUnmodifiableList());

        System.out.println("Unmodifiable List: " + unmodifiableList);

        // it will throw UnsupportedOperationException
        // unmodifiableList.add("Microservices");
    }
}
