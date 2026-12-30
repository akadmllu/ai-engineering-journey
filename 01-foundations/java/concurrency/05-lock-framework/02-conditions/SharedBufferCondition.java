import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SharedBufferCondition {
    private int item;
    private boolean available = false;

    private final Lock lock = new ReentrantLock();

    // Separate waiting conditions for producers and consumers.
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public void produce(int value) throws InterruptedException {
        
        lock.lock();

        try {
            while(available) {
                notFull.await();
            }

            item = value;
            available = true;

            System.out.println("Produced: " + item);

            // Wake a consumer waiting for an avaiable item.
            notEmpty.signal();
        }
        finally {
            lock.unlock();
        }
    }

    public void consume() throws InterruptedException {
        lock.lock();

        try {
            while(!available) {
                notEmpty.await();
            }

            System.out.println("Consumed: " + item);

            available = false;

            // Wake a producer waiting for an empty buffer
            notFull.signal();
        }
        finally {
            lock.unlock();
        }
    }
}
