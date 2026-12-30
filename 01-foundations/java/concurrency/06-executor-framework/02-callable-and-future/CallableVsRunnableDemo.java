import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableVsRunnableDemo {
    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Runnable performs an operation but does not return a result.
        Runnable runnableTask = () -> System.out.println("Runnable: Processing order");

        // Callable performs an operation and returns its result
        Callable<Integer> callableTask = () -> {
            System.out.println("Callable: Calculating final amount");

            int amount = 1000;
            int tax = 100;

            return amount + tax;
        };

        // Submit both tasks to the executor
        Future<?> runnableFuture = executor.submit(runnableTask);
        Future<Integer> callableFuture = executor.submit(callableTask);

        try {
            // Runnable returns no result, so get() returns null.
            System.out.println("Runnable result: " + runnableFuture.get());

            // Callable returns Integer, which we retrieve using Future.
            System.out.println("Callable result: " + callableFuture.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }
    }
}
