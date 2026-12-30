import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FixedDelayDemo {

    public static void main(String[] args) {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        Runnable task = () -> {
            System.out.println(
                    "Started: " + System.currentTimeMillis());

            try {
                Thread.sleep(8000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println(
                    "Completed: " + System.currentTimeMillis());
        };

        scheduler.scheduleWithFixedDelay(
                task,
                0,
                5,
                TimeUnit.SECONDS);
    }
}
