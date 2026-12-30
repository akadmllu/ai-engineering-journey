
public class SharedBuffer {

    // Stores the item produced by the producer and consumed by the consumer.
    private int item;

    // Indicates whether the buffer currently contains an item.
    // false = Buffer is empty.
    // true  = Buffer contains an item.
    //
    // Since the buffer has a capacity of one, it cannot hold multiple items.
    private boolean available = false;


    // synchronized ensures that only one thread at a time can execute
    // this method on the same SharedBuffer object.
    //
    // The producer acquires this object's monitor before entering the method.
    //
    // InterruptedException is declared because wait() can be interrupted.
    public synchronized void produce(int value) throws InterruptedException {

        // Check whether the buffer already contains an item.
        //
        // If available is true, the buffer is full.
        // The producer must wait until the consumer consumes the existing item.
        //
        // Use while instead of if because a waiting thread must recheck
        // the condition after waking up (including after spurious wakeups).
        while (available) {

            // Releases the current object's monitor lock and moves
            // the producer thread into the WAITING state.
            //
            // The producer can proceed only after it is notified
            // and successfully reacquires the monitor lock.
            wait();
        }

        // Buffer is empty, so the producer can safely store the new item.
        item = value;

        // Mark the buffer as full because an item is now available.
        available = true;

        // Display the item produced.
        System.out.println("Produced: " + item);

        // Notify all threads waiting on this object's monitor.
        //
        // In this example, the consumer may be waiting for an item.
        // The notified thread must still reacquire the monitor before proceeding.
        notifyAll();
    }


    // synchronized ensures that only one thread at a time can execute
    // this method on the same SharedBuffer object.
    //
    // The consumer acquires the same object's monitor used by produce().
    public synchronized void consume() throws InterruptedException {

        // Check whether the buffer is empty.
        //
        // If available is false, there is no item to consume.
        // The consumer must wait until the producer adds an item.
        //
        // The while loop ensures that the condition is checked again
        // after the consumer wakes up and reacquires the monitor.
        while (!available) {

            // Releases the current object's monitor lock and moves
            // the consumer thread into the WAITING state.
            //
            // This allows the producer to acquire the same monitor
            // and produce an item.
            wait();
        }

        // An item is available, so the consumer can safely read it.
        System.out.println("Consumed: " + item);

        // Mark the buffer as empty because the item has been consumed.
        // The producer can now produce another item.
        available = false;

        // Notify all threads waiting on this object's monitor.
        //
        // In this example, the producer may be waiting because the buffer
        // was full. It can now wake up and check whether it can produce.
        notifyAll();
    }
}
