import java.util.concurrent.TimeUnit;
import java.util.concurrent.TransferQueue;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockTimeoutDemo {
    
    private static final ReentrantLock lockA = new ReentrantLock();
    private static final ReentrantLock lockB = new ReentrantLock();

    public static void main(String[] args) {
        
        // Thread 1 attempts to acquire A first, then B.
        Thread t1 = new Thread(()-> acquireLocks(lockA, lockB) , "Thread-1");

        // Thread 2 attempts to acquire B first, than A.
        Thread t2 = new Thread(()-> acquireLocks(lockB, lockA) , "Thread-2");

        t1.start();
        t2.start();
    }

    private static void acquireLocks(ReentrantLock first, ReentrantLock second) {

        try {
            // Attempts to acquire the first lock within 2 seconds.
            if (first.tryLock(2, TimeUnit.SECONDS)) {
                try {
                    System.out.println(Thread.currentThread().getName() + " acquired first lock");

                    Thread.sleep(100);

                    // Attempt to acquire the second lock within 2 seconds
                    if (second.tryLock(2, TimeUnit.SECONDS)) {
                        try {
                            System.out.println(Thread.currentThread().getName() + " acquired second lock");
                        }
                        finally {
                            second.unlock();
                        }
                    }
                    else {
                        System.out.println(Thread.currentThread().getName() + " could not acquire second lock. Release first lock");
                    }
                }
                finally {
                    // Always release the first lock, including when a exception occurs.
                    first.unlock();
                }
            }
            else {
                System.out.println(Thread.currentThread().getName() + " could not acquire first lock.");
            }
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
