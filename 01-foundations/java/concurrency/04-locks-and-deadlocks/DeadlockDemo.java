
public class DeadlockDemo {

    // Two shared resources that will be accessed by both threads.
    private static final Object resourceA = new Object();
    private static final Object resourceB = new Object();

    public static void main(String[] args) {

        // Thread 1 acquires Resource A first, then attempts to acquire Resource B.
        Thread t1 = new Thread(() -> {
            synchronized (resourceA) {
                System.out.println("Thread 1 acquired Resource A");

                try {
                    // Gives Thread 2 an opportunity to acquire Resource B.
                    // sleep() does not release the lock on Resource A.
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Thread 1 waiting for Resource B");

                // Thread 1 waits here if Thread 2 already holds Resource B.
                synchronized (resourceB) {
                    System.out.println("Thread 1 acquired Resource B");
                }
            }
        }, "Thread-1");

        // Thread 2 acquires Resource B first, then attempts to acquire Resource A.
        Thread t2 = new Thread(() -> {
            synchronized (resourceB) {
                System.out.println("Thread 2 acquired Resource B");

                try {
                    // Gives Thread 1 an opportunity to acquire Resource A.
                    // Thread 2 continues holding Resource B while sleeping.
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("Thread 2 waiting for Resource A");

                // Thread 2 waits here if Thread 1 already holds Resource A.
                synchronized (resourceA) {
                    System.out.println("Thread 2 acquired Resource A");
                }
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}
