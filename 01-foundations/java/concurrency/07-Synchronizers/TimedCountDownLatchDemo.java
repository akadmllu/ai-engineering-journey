import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class TimedCountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(4);

        for (int i = 1; i <= 3; i++) {

            int serviceId = i;

            new Thread(() -> {

                System.out.println("Service " + serviceId + " initializing...");

                try {
                    Thread.sleep(serviceId * 1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Service " + serviceId + " ready");

                latch.countDown();

            }).start();
        }

        System.out.println("Main thread waiting...");

        boolean completed = latch.await(5, TimeUnit.SECONDS);

        if (completed) {
            System.out.println("All services ready!");
        } else {
            System.out.println("Timeout! Some services are not ready.");
        }
    }
}
