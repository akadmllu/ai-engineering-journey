import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ScheduledShutdownPolicyDemo {

    public static void main(String[] args) throws InterruptedException {

        ScheduledThreadPoolExecutor scheduler = new ScheduledThreadPoolExecutor(2);

        System.out.println("Continue periodic tasks after shutdown: "
                + scheduler.getContinueExistingPeriodicTasksAfterShutdownPolicy());

        System.out.println("Execute delayed tasks after shutdown: "
                + scheduler.getExecuteExistingDelayedTasksAfterShutdownPolicy());

        scheduler.schedule(
                () -> System.out.println("Delayed task executed"),
                5,
                TimeUnit.SECONDS);

        scheduler.scheduleAtFixedRate(
                () -> System.out.println("Periodic task executed"),
                0,
                2,
                TimeUnit.SECONDS);

        Thread.sleep(3000);

        System.out.println("Initiating shutdown...");
        scheduler.shutdown();

        scheduler.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Scheduler terminated: "
                + scheduler.isTerminated());
    }
}