import java.util.Arrays;
import java.util.List;

public class Java8Q7 {

    public static void main(String[] args) {


        List<Integer> numbers = Arrays.asList(1, 4, 6, 8, 3, 10, 5, 7);

        // Sum of numbers greater than 5 using streams
        int sum = numbers.stream()
                .filter(n -> n > 5)
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println("Sum of numbers greater than 5: " + sum);
    }
}
