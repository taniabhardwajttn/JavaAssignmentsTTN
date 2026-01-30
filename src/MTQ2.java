class Counter {

    int count = 0;

    // synchronized method
    synchronized void add() {
        count++;
        System.out.println(Thread.currentThread().getName() + " count = " + count);
    }

    // synchronized block
    void addBlock() {
        synchronized (this) {
            count++;
            System.out.println(Thread.currentThread().getName() + " count = " + count);
        }
    }
}

class Threads extends Thread {

    Counter counter;

    Threads(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        counter.add();
        counter.addBlock();
    }
}

public class MTQ2 {

    public static void main(String[] args) {

        Counter counter = new Counter();

        Threads t1 = new Threads(counter);
        Threads t2 = new Threads(counter);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}
