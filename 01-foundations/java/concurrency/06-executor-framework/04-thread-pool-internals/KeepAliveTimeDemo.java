import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class KeepAliveTimeDemo {
    public static void main(String[] args) throws InterruptedException {
        
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 5, TimeUnit.SECONDS, new ArrayBlockingQueue<>(2));

        // Keep the two core workers occupied.
        CountDownLatch coreStarted = new CountDownLatch(2);
        CountDownLatch releaseTasks = new CountDownLatch(1);

        for (int i = 1; i <= 2; i++) {
            executor.execute(() -> {
                coreStarted.countDown();

                try{
                    releaseTasks.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        coreStarted.await();

        // Force creation of two additional workers.
        for (int i = 3; i <= 6 ; i++) {
            executor.execute(() -> {
                try{
                    releaseTasks.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        System.out.println("Pool size before release:" + executor.getPoolSize());

        // Release all four workers.
        releaseTasks.countDown();

        // Wait for tasks to finish
        Thread.sleep(1000);

        System.out.println("Pool size after release:" + executor.getPoolSize());

        // Wait longer than 5 seconds keepAliveTime.
        Thread.sleep(6000);

        System.out.println("Pool size after keepAliveTime:" + executor.getPoolSize());;

        executor.shutdown();
    }
}
