public class Q5 {

    public static void main(String[] args) {

        Student s1 = new Student("Tania", 101, 22);
        Student s2 = new Student("Tania", 101, 22);
        Student s3 = new Student("Rahul", 102, 23);

        // Using equals() to compare records
        System.out.println("s1 equals s2: " + s1.equals(s2)); // true
        System.out.println("s1 equals s3: " + s1.equals(s3)); // false

        // Static counter
        System.out.println("Total Student objects created: " + Student.getCount());
    }
}

/* Immutable Student record */
record Student(String name, int id, int age) {

    // static counter
    private static int count = 0;

    // Compact constructor
    public Student {
        count++; // increment on each object creation
    }

    // static method to access counter
    public static int getCount() {
        return count;
    }
}
