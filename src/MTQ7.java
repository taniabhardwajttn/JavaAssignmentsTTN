import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MTQ7 {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== SingleThreadExecutor ===");
        runExecutor(Executors.newSingleThreadExecutor());

        System.out.println("\n=== FixedThreadPool ===");
        runExecutor(Executors.newFixedThreadPool(3));

        System.out.println("\n=== CachedThreadPool ===");
        runExecutor(Executors.newCachedThreadPool());
    }

    //Common method to submit tasks and wait for completion
    private static void runExecutor(ExecutorService executor) throws InterruptedException {

        for (int i = 1; i <= 5; i++) {
            int taskId = i;
            executor.submit(() -> {
                System.out.println(
                        "Task " + taskId + " running on " + Thread.currentThread().getName()
                );
                try {
                    Thread.sleep(1000); // simulate work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown(); // stop accepting new tasks
        executor.awaitTermination(10, TimeUnit.SECONDS); // wait for all tasks

        System.out.println("All tasks completed");
    }
}
