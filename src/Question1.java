//Write a class with FirstName, LastName & age field.
// Print Firstname, LastName & age using static block, static method & static variable respectively.
public class Question1 {
    static int age = 23; //static int age var

    static{ //static block for Firstname
        String Firstname = "Tania";
        System.out.println("Firstname: "+ Firstname);
    }

    static void printLastName(){ //static method for LastName
        String LastName = "Bhardwaj";
        System.out.println("Lastname: " + LastName);
    }

    public static void main(String[] args) {
        //static block will execute automatically.
        //Calling Static method.
        printLastName();
        //static variable
        System.out.println("Age: " + age);
    }

}
