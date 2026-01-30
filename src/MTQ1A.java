class MyTask implements Runnable {

    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " started");
            Thread.sleep(1000); // sleep for 1 second
            System.out.println(Thread.currentThread().getName() + " finished");
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}

public class MTQ1A {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new MyTask(), "Thread-1");
        Thread t2 = new Thread(new MyTask(), "Thread-2");

        t1.start();
        t2.start();

        t1.join(); // main waits for t1
        t2.join(); // main waits for t2

        System.out.println("Main thread finished");
    }
}
