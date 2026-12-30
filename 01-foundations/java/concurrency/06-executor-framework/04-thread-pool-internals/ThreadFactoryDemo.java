import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadFactoryDemo {

    public static void main(String[] args) {

        //ThreadFactory factory = new CustomThreadFactory();

        // We can replace the CustomThreadFactory class with a lambda.

        AtomicInteger counter = new AtomicInteger(1);

        ThreadFactory factory = task -> {
            Thread thread = new Thread(
                    task,
                    "payment-worker-" + counter.getAndIncrement());

            thread.setDaemon(false);

            return thread;
        };

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2),
                factory);

        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.execute(() -> {
                System.out.println(
                        "Task " + taskId +
                                " running on " +
                                Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}
