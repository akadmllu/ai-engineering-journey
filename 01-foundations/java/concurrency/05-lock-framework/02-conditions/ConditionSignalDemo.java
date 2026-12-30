import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionSignalDemo {

    private static final Lock lock = new ReentrantLock();
    private static final Condition condition = lock.newCondition();

    private static void waitingTask() {

        lock.lock();

        try {
            System.out.println(
                Thread.currentThread().getName() + " is waiting"
            );

            condition.await();

            System.out.println(
                Thread.currentThread().getName() + " resumed"
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(ConditionSignalDemo::waitingTask, "Thread-1");
        Thread t2 = new Thread(ConditionSignalDemo::waitingTask, "Thread-2");
        Thread t3 = new Thread(ConditionSignalDemo::waitingTask, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        // Give all three threads time to enter await().
        Thread.sleep(1000);

        lock.lock();

        try {
            System.out.println("Main thread calling signalAll()");
            condition.signalAll();

        } finally {
            lock.unlock();
        }

        t1.join();
        t2.join();
        t3.join();
    }
}