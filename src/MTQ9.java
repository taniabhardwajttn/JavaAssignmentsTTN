import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MTQ9 {

    public static void main(String[] args) throws InterruptedException {

        // shutdown()
        ExecutorService executor1 = Executors.newSingleThreadExecutor();

        executor1.submit(() -> {
            System.out.println("Task started (shutdown)");
            Thread.sleep(2000);
            System.out.println("Task completed (shutdown)");
            return null;
        });

        executor1.shutdown(); // graceful
        System.out.println("shutdown() called\n");

        Thread.sleep(3000);

        // shutdownNow()
        ExecutorService executor2 = Executors.newSingleThreadExecutor();

        executor2.submit(() -> {
            System.out.println("Task started (shutdownNow)");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Task interrupted (shutdownNow)");
            }
        });

        executor2.shutdownNow(); // force
        System.out.println("shutdownNow() called");
    }
}
