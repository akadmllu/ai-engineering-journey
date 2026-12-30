
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ShutdownDemo {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // Submit five independent tasks.
        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.submit(() -> {

                System.out.println(
                    "Task " + taskId + " started by "
                    + Thread.currentThread().getName()
                );

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Task " + taskId + " completed");
            });
        }

        // Stop accepting new tasks, but allow submitted tasks to finish.
        executor.shutdown();

        System.out.println("Shutdown initiated");

        System.out.println("Is shutdown? " + executor.isShutdown());

        System.out.println("Is terminated? " + executor.isTerminated());
    }
}
