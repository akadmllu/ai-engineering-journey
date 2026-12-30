import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExceptionDemo {

    public static void main(String[] args) throws Exception {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        ScheduledFuture<?> future = scheduler.scheduleAtFixedRate(
                () -> {
                    System.out.println("Task executing");

                    throw new RuntimeException("Something went wrong");
                },
                0,
                2,
                TimeUnit.SECONDS);

        try {
            future.get();
        } catch (ExecutionException e) {
            System.out.println("Task failed: " + e.getCause());
        }

        System.out.println("Is task done? " + future.isDone());

        scheduler.shutdown();
    }
}