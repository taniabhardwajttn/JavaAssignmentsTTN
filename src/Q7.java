import java.util.stream.Stream;

public class Q7 {

    public static void main(String[] args) {

        // Java 9 iterate() with condition
        Stream<Integer> stream =
                Stream.iterate(1, n -> n <= 10, n -> n + 1);

        stream.forEach(System.out::println);
    }
}
