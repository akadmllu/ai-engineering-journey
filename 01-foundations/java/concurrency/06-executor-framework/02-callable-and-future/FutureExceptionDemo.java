import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureExceptionDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<Integer> future = executor.submit(() -> {
            System.out.println("Task executing");
            return 10 / 0;
        });

        try {
            // Wait for task completion and retrieves its result
            Integer result = future.get();

            System.out.println("Result: " + result);
            
        } catch (ExecutionException e) {

            // ExecutionException wraps the original task exception.
            System.out.println("Task failed");
            System.out.println("Original cause: " + e.getCause());

        } catch (InterruptedException e) {

            // Restore interruption status if the main thread is interrupted.
            Thread.currentThread().interrupt();

        } finally {
            executor.shutdown();
        }
    }
}
