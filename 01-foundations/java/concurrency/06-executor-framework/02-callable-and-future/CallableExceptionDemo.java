
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExceptionDemo {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        // Callable is allowed to throw checked exceptions.
        Callable<String> task = () -> {

            System.out.println("Task started");

            // Simulate a checked exception during processing.
            throw new IOException("Unable to read order details");
        };

        Future<String> future = executor.submit(task);

        try {
            // Wait for the task and retrieve its result.
            String result = future.get();

            System.out.println("Result: " + result);

        } catch (ExecutionException e) {

            // Future.get() wraps the original task exception.
            System.out.println("Task execution failed");

            // Retrieve the original exception.
            System.out.println("Original exception: " + e.getCause());

        } catch (InterruptedException e) {

            // Restore the interrupt status of the waiting thread.
            Thread.currentThread().interrupt();

        } finally {
            executor.shutdown();
        }
    }
}
