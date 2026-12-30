import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolExecutorDemo {
    public static void main(String[] args) throws InterruptedException {
        
        CountDownLatch coreStarted = new CountDownLatch(2);
        CountDownLatch releaseTaks = new CountDownLatch(1);
        
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, // corePoolSize : Number of core worker threads
            4, // maximumPoolSize : Maximum number of worker threads
            10, // keepAliveTime : How long extra idle threads stay alive
            TimeUnit.SECONDS, // keepAliveTime time format
            new ArrayBlockingQueue<>(2) // workQueue : Holds tasks waiting for execution
        );

        // Submit first two tasks to occupy core threads.
        for (int i = 1; i <= 2; i++) {
            int taskId = i;

            executor.execute(() -> {
                System.out.println("Task " + taskId + " running on " + Thread.currentThread().getName());

                coreStarted.countDown();

                try {
                    releaseTaks.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            
        }

        // Ensure both core thread are occupied
        coreStarted.await();

        // Submit five more tasks
        for (int i = 3; i <= 7; i++) {
            int taskId = i;

            try {
                executor.execute(() -> {
                    System.out.println("Task " + taskId + " running on " + Thread.currentThread().getName());

                    try {
                        releaseTaks.await();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
              
                System.out.println("Task " + taskId + " accepted");
            } catch (RejectedExecutionException e) {
                System.out.println("Task " + taskId + " rejected");
            }
        }

        System.out.println("Pool size: " + executor.getPoolSize());
        System.out.println("Active threads: " + executor.getActiveCount());
        System.out.println("Queue size: " + executor.getQueue().size());

        // Allow all running task to finish.
        releaseTaks.countDown();

        executor.shutdown();

    }
}
