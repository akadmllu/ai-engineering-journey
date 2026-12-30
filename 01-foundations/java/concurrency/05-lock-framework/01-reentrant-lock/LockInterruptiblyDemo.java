import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockInterruptiblyDemo {
    private static final Lock lock = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {
        
        // Main thread acquires the lock first.
        lock.lock();

        Thread worker = new Thread(() -> {
            System.out.println("Worker attempting to acquire lock");

            try {
                // Wait for the lock, but allow interruption.
                lock.lockInterruptibly();

                try {
                    System.out.println("Worker acquired lock");
                }
                finally {
                    lock.unlock();
                }
            }
            catch (InterruptedException e) {
                System.out.println("Worker interrupted while waiting for lock");
                Thread.currentThread().interrupt();
            }
        }, "Worker");

        worker.start();

        // Give the worker time to reach lockInterruptible()
        Thread.sleep(1000);

        System.out.println("Main thread interrupting worker");
        worker.interrupt();

        worker.join();

        // Main thread release the lock.
        lock.unlock();

        System.out.println("Main thread release lock");
    }
}
