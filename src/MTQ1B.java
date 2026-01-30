class MyThread extends Thread {

    public void run() {
        try {
            System.out.println(getName() + " started");
            Thread.sleep(1000);   // sleep for 1 second
            System.out.println(getName() + " finished");
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}

public class MTQ1B {

    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();

        t1.join();   // main waits for t1
        t2.join();   // main waits for t2

        System.out.println("Main thread finished");
    }
}
