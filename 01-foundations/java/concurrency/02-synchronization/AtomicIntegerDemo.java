
import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntegerDemo {

    // Shared counters accessed by two threads each.
    private static int normalCount = 0;

    // Volatile ensures visibility, but does not make count++ atomic.
    private static volatile int volatileCount = 0;

    // AtomicInteger provides thread-safe atomic operations.
    private static AtomicInteger atomicCount = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {

        // Each task increments its respective counter 100,000 times.
        Runnable normalTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                normalCount++;
            }
        };

        Runnable volatileTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                volatileCount++;
            }
        };

        Runnable atomicTask = () -> {
            for (int i = 0; i < 100_000; i++) {
                // incrementAndGet() performs the increment atomically.
                atomicCount.incrementAndGet();
            }
        };

        // Two threads operate on each counter concurrently.
        Thread t1 = new Thread(normalTask);
        Thread t2 = new Thread(normalTask);

        Thread t3 = new Thread(volatileTask);
        Thread t4 = new Thread(volatileTask);

        Thread t5 = new Thread(atomicTask);
        Thread t6 = new Thread(atomicTask);

        t1.start();
        t2.start();

        t3.start();
        t4.start();

        t5.start();
        t6.start();

        // Wait for all worker threads to finish before reading counters.
        t1.join();
        t2.join();

        t3.join();
        t4.join();

        t5.join();
        t6.join();

        System.out.println("Normal count: " + normalCount);
        System.out.println("Volatile count: " + volatileCount);
        System.out.println("Atomic count: " + atomicCount.get());
    }
}
