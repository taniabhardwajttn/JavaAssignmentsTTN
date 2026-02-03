public class Q6 {

    public static void main(String[] args) {

        User u1 = new Learner();
        User u2 = new Instructor();
        User u3 = new Staff();

        u1.role();
        u2.role();
        u3.role();
    }
}

/* Sealed parent class */
sealed class User permits Learner, Instructor, Staff {

    public void role() {
        System.out.println("I am a user");
    }
}

/* final child - cannot be extended */
final class Learner extends User {
    @Override
    public void role() {
        System.out.println("I am a learner");
    }
}

/* sealed child - restricted further */
sealed class Instructor extends User permits TeachingAssistant {
    @Override
    public void role() {
        System.out.println("I am an instructor");
    }
}

/* final grandchild */
final class TeachingAssistant extends Instructor {
    @Override
    public void role() {
        System.out.println("I am a teaching assistant");
    }
}

/* non-sealed child - open for extension */
non-sealed class Staff extends User {
    @Override
    public void role() {
        System.out.println("I am staff");
    }
}

/* allowed because Staff is non-sealed */
class Manager extends Staff {
    @Override
    public void role() {
        System.out.println("I am a manager");
    }
}
