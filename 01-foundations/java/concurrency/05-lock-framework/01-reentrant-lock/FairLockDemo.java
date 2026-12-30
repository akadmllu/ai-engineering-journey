import java.util.concurrent.locks.ReentrantLock;

public class FairLockDemo {
    public static void main(String[] args) throws InterruptedException{
        
        System.out.println("========== Non-Fair Lock ==========");
        testLock(new ReentrantLock(false));

        System.out.println("========== Fair Lock ==========");
        testLock(new ReentrantLock(true));
    }

    private static void testLock(ReentrantLock lock) throws InterruptedException {
        
        // Main thread holds the lock while worker threads are started.
        lock.lock();

        Thread t1 = new Thread(() -> useLock(lock), "Thread-1");
        Thread t2 = new Thread(() -> useLock(lock), "Thread-2");
        Thread t3 = new Thread(() -> useLock(lock), "Thread-3");

        try {
            // Start worker one by one and wait until each is queued.
            t1.start();
            
            // hasQueuedThread() helps us ensure workers enter the waiting queue in the intended order.
            // Thread.yield() gives other threads an opportunity to execute.
            
            while(!lock.hasQueuedThread(t1)) {
                Thread.yield();
            }

            t2.start();
            while(!lock.hasQueuedThread(t2)) {
                Thread.yield();
            }

            t3.start();
            while(!lock.hasQueuedThread(t3)) {
                Thread.yield();
            }
        }
        finally {
            // Release this lock allows the queued workers to compete for it
            lock.unlock();
        }

        // Wait for all workers before testing the next lock.
        t1.join();
        t2.join();
        t3.join();
    }

    private static void useLock(ReentrantLock lock) {
        lock.lock();

        try {
            System.out.println(Thread.currentThread().getName() + " acquired the lock");
        }
        finally {
            lock.unlock();
        }
    }
}
