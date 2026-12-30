import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class AwaitTerminationDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 3; i++) {
            int taskId = i;

            executor.submit(() -> {
                try {
                    System.out.println("Task " + taskId + " started");

                    Thread.sleep(2000);

                    System.out.println("Task " + taskId + " completed");
                } catch (InterruptedException e) {

                    System.out.println("Task " + taskId + " interrupted");

                    Thread.currentThread().interrupt();
                }
            });
        }
        executor.shutdown();

        boolean terminated = false;

        try {
            terminated = executor.awaitTermination(6, TimeUnit.SECONDS);

            if (!terminated) {
                System.out.println("Timeout! Forcing shutdown...");
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Is shutdown? " + executor.isShutdown());
        System.out.println("Is terminated? " + executor.isTerminated());
        System.out.println("Terminated within timeout? " + terminated);
    }
}
