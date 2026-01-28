//Write a program to display values of enums using a constructor & getPrice() method (Example display house & their prices)
// Enum representing different houses with prices
enum House {
    APARTMENT(5000000),
    VILLA(12000000),
    BUNGALOW(20000000),
    COTTAGE(8000000);

    private int price;

    // Constructor
    House(int price) {
        this.price = price;
    }

    // Getter method
    public int getPrice() {
        return price;
    }
}

public class Question11 {
    public static void main(String[] args) {

        // Display enum values and their prices
        for (House house : House.values()) {
            System.out.println(house + " costs ₹" + house.getPrice());
        }
    }
}
