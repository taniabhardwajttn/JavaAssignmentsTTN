interface MyInterface {

    //Abstract
    void display();

    //Default
    default void defaultMethod() {
        System.out.println("Default method from interface");
    }

    //Static
    static void staticMethod() {
        System.out.println("Static method from interface");
    }
}

public class Java8Q6 implements MyInterface {

    // Implement abstract method
    @Override
    public void display() {
        System.out.println("Display method implemented in class");
    }

    public static void main(String[] args) {

        Java8Q6 obj = new Java8Q6();

        //abstract method
        obj.display();

        //default method (using object)
        obj.defaultMethod();

        //static method (using interface name)
        MyInterface.staticMethod();
    }
}
