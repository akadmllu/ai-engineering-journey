import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledCancellationDemo {

    public static void main(String[] args) throws InterruptedException {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task = () -> {
            System.out.println("Task executing: " +
                    Thread.currentThread().getName());
        };

        ScheduledFuture<?> future = scheduler.scheduleAtFixedRate(
                task,
                0,
                2,
                TimeUnit.SECONDS);

        Thread.sleep(7000);

        System.out.println("Cancelling task...");
        future.cancel(false);

        System.out.println("Is cancelled? " + future.isCancelled());
        System.out.println("Is done? " + future.isDone());

        scheduler.shutdown();
    }
}