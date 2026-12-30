
public class ConsistentLockOrderDemo {

    // Shared resources accessed by both threads.
    private static final Object resourceA = new Object();
    private static final Object resourceB = new Object();

    public static void main(String[] args) {

        // Both threads follow the same lock acquisition order: A, then B.
        Thread t1 = new Thread(() -> {
            synchronized (resourceA) {
                System.out.println("Thread 1 acquired Resource A");

                try {
                    // Gives Thread 2 an opportunity to attempt acquiring Resource A.
                    // Thread 1 retains Resource A while sleeping.
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                synchronized (resourceB) {
                    System.out.println("Thread 1 acquired Resource B");
                    System.out.println("Thread 1 completed.");
                }
            }
        }, "Thread-1");

        // Consistent lock ordering prevents circular wait between the threads.
        Thread t2 = new Thread(() -> {
            synchronized (resourceA) {
                System.out.println("Thread 2 acquired Resource A");

                try {
                    // Thread 2 also retains Resource A while sleeping.
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                synchronized (resourceB) {
                    System.out.println("Thread 2 acquired Resource B");
                    System.out.println("Thread 2 completed.");
                }
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}
