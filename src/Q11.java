import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map;

public class Q11 {

    public static void main(String[] args) {

        // Using NavigableMap (TreeMap) in Java 17
        NavigableMap<Integer, String> map = new TreeMap<>();

        // put (acts like ordered insertion)
        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Hibernate");

        System.out.println("Initial Map: " + map);

        // firstEntry()
        System.out.println("firstEntry(): " + map.firstEntry());

        // lastEntry()
        System.out.println("lastEntry(): " + map.lastEntry());

        // pollFirstEntry()
        Map.Entry<Integer, String> firstRemoved = map.pollFirstEntry();
        System.out.println("pollFirstEntry(): " + firstRemoved);
        System.out.println("Map after pollFirstEntry: " + map);

        // pollLastEntry()
        Map.Entry<Integer, String> lastRemoved = map.pollLastEntry();
        System.out.println("pollLastEntry(): " + lastRemoved);
        System.out.println("Map after pollLastEntry: " + map);

        // Reversed view (equivalent to reversed())
        NavigableMap<Integer, String> reversedMap = map.descendingMap();
        System.out.println("Reversed Map: " + reversedMap);
    }
}
