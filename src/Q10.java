import java.util.Deque;
import java.util.LinkedList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Collections;
import java.util.ArrayList;

public class Q10 {

    public static void main(String[] args) {

        /*
           LIST (Using Deque)
         */

        Deque<String> list = new LinkedList<>();

        // addFirst & addLast
        list.addFirst("Java");
        list.addLast("Spring");
        list.addLast("Hibernate");

        System.out.println("List after addFirst & addLast: " + list);

        // getFirst & getLast
        System.out.println("getFirst(): " + list.getFirst());
        System.out.println("getLast(): " + list.getLast());

        // removeFirst & removeLast
        list.removeFirst();
        list.removeLast();

        System.out.println("List after removeFirst & removeLast: " + list);

        // reversed (manual in Java 17)
        List<String> reversedList = new ArrayList<>(list);
        Collections.reverse(reversedList);
        System.out.println("Reversed List: " + reversedList);

        /*
           SET (Using LinkedHashSet)
        */

        Set<Integer> set = new LinkedHashSet<>();

        // add elements (ordered)
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("\nSet elements: " + set);

        // getFirst & getLast (manual)
        Integer first = set.iterator().next();
        Integer last = null;
        for (Integer i : set) {
            last = i;
        }

        System.out.println("getFirst(): " + first);
        System.out.println("getLast(): " + last);

        // removeFirst & removeLast (manual)
        set.remove(first);
        set.remove(last);

        System.out.println("Set after removeFirst & removeLast: " + set);

        // reversed set (manual)
        List<Integer> reversedSetList = new ArrayList<>(set);
        Collections.reverse(reversedSetList);
        System.out.println("Reversed Set: " + reversedSetList);
    }
}
