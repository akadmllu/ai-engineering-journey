import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorDemo {

    public static void main(String[] args) {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        System.out.println("Task scheduled: " + System.currentTimeMillis());

        scheduler.schedule(
                () -> System.out.println(
                        "Task executed: " + System.currentTimeMillis()),
                5,
                TimeUnit.SECONDS);

        scheduler.shutdown();
    }
}