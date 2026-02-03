import java.util.List;
import java.util.Set;
import java.util.Map;

public class Q2 {

    public static void main(String[] args) {

        //List.of()
        List<String> languages = List.of("Hindi", "English", "French");
        System.out.println("List: " + languages);

        // Set.of()
        Set<Integer> numbers = Set.of(10, 20, 30);
        System.out.println("Set: " + numbers);

        // Map.of()
        Map<Integer, String> students = Map.of(
                1, "Amit",
                2, "Neha",
                3, "Rahul"
        );
        System.out.println("Map: " + students);

        //thse collections are immutable
    }
}
