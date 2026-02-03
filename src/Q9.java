import java.util.Objects;

public class Q9 {

    public static void main(String[] args) {

        StudentInfo s1 = new StudentInfo(1, "Tania", "10th");
        StudentInfo s2 = new StudentInfo(1, "Tania", "10th");
        StudentInfo s3 = new StudentInfo(2, "Rahul", "11th");

        // equals() demonstration
        System.out.println("s1 equals s2: " + s1.equals(s2)); // true
        System.out.println("s1 equals s3: " + s1.equals(s3)); // false

        // hashCode() demonstration
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());
        System.out.println("s3 hashCode: " + s3.hashCode());
    }
}

/* Renamed record to avoid conflict */
record StudentInfo(Integer id, String name, String standard) {

    // Compact constructor with null check
    public StudentInfo {
        Objects.requireNonNull(id, "id cannot be null");
        Objects.requireNonNull(name, "name cannot be null");
        Objects.requireNonNull(standard, "standard cannot be null");
    }
}
