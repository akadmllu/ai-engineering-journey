
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutdownNowDemo {

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Ensures both worker threads have started before shutdown.
        CountDownLatch startedTasks = new CountDownLatch(2);

        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.submit(() -> {

                try {
                    System.out.println("Task " + taskId + " started");

                    startedTasks.countDown();

                    Thread.sleep(5000);

                    System.out.println("Task " + taskId + " completed");

                } catch (InterruptedException e) {

                    System.out.println("Task " + taskId + " interrupted");

                    Thread.currentThread().interrupt();
                }
            });
        }

        // Wait until both worker threads have started their tasks.
        startedTasks.await();

        // Interrupt running tasks and retrieve queued tasks.
        List<Runnable> pendingTasks = executor.shutdownNow();

        System.out.println("Shutdown requested");

        System.out.println("Tasks never started: " + pendingTasks.size());
    }
}
