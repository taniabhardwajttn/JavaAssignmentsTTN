public class MTQ3 extends Thread {

    private volatile boolean flag = false;

    public void run() {
        while (!flag) {
            // Do some work
        }
        System.out.println("Thread has finished its execution.");
    }

    public static void main(String[] args) throws InterruptedException {

        MTQ3 thread = new MTQ3();
        thread.start();

        // Allow some time for the thread to execute
        Thread.sleep(1000);

        // Set the flag to true
        thread.flag = true;

        // Wait for the thread to complete
        thread.join();

        System.out.println("Main thread exiting.");
    }
}
