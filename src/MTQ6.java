import java.util.concurrent.locks.ReentrantLock;

public class MTQ6 {

    static ReentrantLock lock1 = new ReentrantLock();
    static ReentrantLock lock2 = new ReentrantLock();

    public static void main(String[] args) {

        // Thread 1
        Thread t1 = new Thread(() -> {
            try {
                lock1.lock();
                System.out.println("Thread 1 acquired lock1");

                Thread.sleep(1000);

                lock2.lock();
                System.out.println("Thread 1 acquired lock2");

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                lock2.unlock();
                lock1.unlock();
            }
        });

        // Thread 2
        Thread t2 = new Thread(() -> {
            try {
                lock1.lock();   // SAME ORDER as thread 1
                System.out.println("Thread 2 acquired lock1");

                Thread.sleep(1000);

                lock2.lock();
                System.out.println("Thread 2 acquired lock2");

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                lock2.unlock();
                lock1.unlock();
            }
        });

        t1.start();
        t2.start();
    }
}
