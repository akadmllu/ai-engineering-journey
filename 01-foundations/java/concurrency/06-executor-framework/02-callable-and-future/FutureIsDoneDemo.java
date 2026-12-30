import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureIsDoneDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Future<String> future = executor.submit(() -> {
            System.out.println("Task started");

            // Simulate a task that takes two seconds.
            Thread.sleep(2000);

            return "Success";
        });

        try {
            // check the task status without blocking.
            System.out.println("Is task done? " + future.isDone());

            // Give the worker time to finish its task.
            Thread.sleep(2500);

            System.out.println("Is task done? " + future.isDone());

            // Retrieve the result after completion
            System.out.println("Result: " + future.get());
        } catch (Exception e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
