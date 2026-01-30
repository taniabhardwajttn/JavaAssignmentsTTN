import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.Random;

public class MTQ8 {

    public static void main(String[] args) throws Exception {

        //ExecutorService
        ExecutorService executor = Executors.newSingleThreadExecutor();

        //Callable task
        Callable<Integer> task = () -> {
            Random random = new Random();
            int number = random.nextInt(100); // 0 to 99
            System.out.println("Generated number by thread: "
                    + Thread.currentThread().getName());
            return number;
        };

        //Submit task and get Future
        Future<Integer> future = executor.submit(task);

        Integer result = future.get(); // waits if needed
        System.out.println("Random number received: " + result);

        // Shutdown executor
        executor.shutdown();
    }
}
