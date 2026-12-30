import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureCancelDemo {
    public static void main(String[] args) {
        
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(() -> {

            try {
                System.out.println("Task started");

                // Simulate a long-running operation
                Thread.sleep(5000);

                return "Success";
            } catch (InterruptedException e) {
                // The task received an interruption request.
                System.out.println("Task was interrupted");

                Thread.currentThread().interrupt();
                return "Interrupted";
            }
        });

        try {
            // Allow the worker to start executing
            Thread.sleep(1000);

            // Request cancellation and interruption
            boolean cancelled = future.cancel(true);

            System.out.println("Cancellation successful: " + cancelled);
            System.out.println("Is cancelled: " + future.isCancelled());
            System.out.println("Is done: " + future.isDone());

            // A cancelled Future cannot provide its result.
            System.out.println("Result: " + future.get());

        } catch (CancellationException e) {
            System.out.println("Cannot retrieve result: task was cancelled");
        } catch (ExecutionException e) {
            System.out.println("Task execution failed: " + e.getCause());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            executor.shutdown();
        }
    }
}