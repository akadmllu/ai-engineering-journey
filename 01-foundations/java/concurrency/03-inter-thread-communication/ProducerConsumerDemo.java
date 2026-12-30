
public class ProducerConsumerDemo {

    public static void main(String[] args) {

        // 1. Create a single shared buffer.
        // Both producer and consumer threads will operate on this same object.
        SharedBuffer buffer = new SharedBuffer();

        // 2. Create Producer Runnable.
        // Producer generates five items: 10, 20, 30, 40 and 50.
        Runnable producer = () -> {

            int item = 10;

            while (item <= 50) {
                try {
                    // Attempt to produce an item in the shared buffer.
                    // If the buffer is full, produce() waits until space is available.
                    buffer.produce(item);

                } catch (InterruptedException e) {

                    // Restore the interrupted status because wait() clears it
                    // when InterruptedException is thrown.
                    Thread.currentThread().interrupt();

                    // Stop producing if this thread is interrupted.
                    return;
                }

                item += 10;
            }
        };

        // 3. Create Consumer Runnable.
        // Consumer consumes exactly five items from the shared buffer.
        Runnable consumer = () -> {

            for (int i = 0; i < 5; i++) {
                try {
                    // Attempt to consume an item from the shared buffer.
                    // If the buffer is empty, consume() waits for an item.
                    buffer.consume();

                } catch (InterruptedException e) {

                    // Restore the interrupted status.
                    Thread.currentThread().interrupt();

                    // Stop consuming if this thread is interrupted.
                    return;
                }
            }
        };

        // 4. Create separate Thread objects for producer and consumer.
        // Both threads receive the same shared buffer through their Runnable tasks.
        Thread producerThread = new Thread(producer, "Producer");
        Thread consumerThread = new Thread(consumer, "Consumer");

        // 5. Start both threads.
        // start() creates independent execution paths and invokes run().
        producerThread.start();
        consumerThread.start();

        try {
            // Main thread waits until the producer finishes execution.
            producerThread.join();

            // Main thread waits until the consumer finishes execution.
            consumerThread.join();

        } catch (InterruptedException e) {

            // Restore the main thread's interrupted status.
            Thread.currentThread().interrupt();
        }
    }
}
