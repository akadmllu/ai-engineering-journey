import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;

public class FutureTimeoutDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(() -> {
            System.out.println("Task started.");

            Thread.sleep(5000);

            System.out.println("Task completed");

            return "Success";
        });

        try {
            // Wait for maximum of two seconds.
            String result = future.get(2, TimeUnit.SECONDS);

            System.out.println("Result: " + result);
        } catch (TimeoutException e) {
            System.out.println("Task timed out");

            // Check task status before cancellation.
            System.out.println("Is task done? " + future.isDone());

            // Request cancellation.
            boolean cancelled = future.cancel(true);

            System.out.println("Cancellation successful: " + cancelled);
            System.out.println("Is cancelled: " + future.isCancelled());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
