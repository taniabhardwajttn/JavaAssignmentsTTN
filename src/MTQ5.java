import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

// runnable
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable is running");
    }
}

// callable
class MyCallable implements Callable<Integer> {
    public Integer call() {
        return 12 + 2;
    }
}

public class MTQ5 {

    public static void main(String[] args) throws Exception {

        // runnable
        Thread t1 = new Thread(new MyRunnable());
        t1.start();

        // callable
        MyCallable callable = new MyCallable();
        FutureTask<Integer> futureTask = new FutureTask<>(callable);
        Thread t2 = new Thread(futureTask);
        t2.start();

        // result from callable
        Integer result = futureTask.get();
        System.out.println("Callable result: " + result);
    }
}
