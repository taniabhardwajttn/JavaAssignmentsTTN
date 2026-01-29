// First interface
interface InterfaceA {

    default void show() {
        System.out.println("Show method from InterfaceA");
    }
}

// Second interface
interface InterfaceB {

    default void show() {
        System.out.println("Show method from InterfaceB");
    }
}

public class Java8Q3 implements InterfaceA, InterfaceB {

    // Mandatory override to resolve ambiguity
    @Override
    public void show() {
        // Calling specific interface method
        InterfaceA.super.show();
        InterfaceB.super.show();
    }

    public static void main(String[] args) {

        Java8Q3 obj = new Java8Q3();
        obj.show();
    }
}
