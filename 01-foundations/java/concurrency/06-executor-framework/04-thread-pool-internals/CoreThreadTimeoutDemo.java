
import java.util.concurrent.*;

public class CoreThreadTimeoutDemo {

    public static void main(String[] args) throws InterruptedException {

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                5,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2));

        executor.allowCoreThreadTimeOut(true);

        executor.execute(() -> System.out.println("Task 1: " + Thread.currentThread().getName()));

        executor.execute(() -> System.out.println("Task 2: " + Thread.currentThread().getName()));

        Thread.sleep(1000);

        System.out.println("Pool size after tasks: " + executor.getPoolSize());

        Thread.sleep(6000);

        System.out.println("Pool size after timeout: " + executor.getPoolSize());

        executor.shutdown();
    }
}
