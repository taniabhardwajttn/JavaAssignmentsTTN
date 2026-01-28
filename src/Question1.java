import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Question1 {

    public static void main(String[] args) {

        // Define a List of Float
        List<Float> numbers = new ArrayList<>();

        //Insert 5 floating point numbers
        numbers.add(10.5f);
        numbers.add(25.25f);
        numbers.add(38.75f);
        numbers.add(26.0f);
        numbers.add(12.5f);

        // Use Iterator to calculate sum
        Iterator<Float> iterator = numbers.iterator();
        float sum = 0.0f;

        while (iterator.hasNext()) {
            sum += iterator.next();
        }

        //Display the sum
        System.out.println("Sum of floating point numbers = " + sum);
    }
}
