public class VolatileDemo {
     /*
     * Shared flag used to control the worker thread.
     *
     * volatile ensures that when one thread updates this variable,
     * other threads reading it observe the latest value.
     */
    private static boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        
        // Worker thread keeps running while the flat is true.
        Thread worker = new Thread(() -> {
            while (running) {
                try {
                    // Simulate some work and avoid continuously busy-waiting.
                    Thread.sleep(100);
                }
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("Worker thread stopped.");
        }, "Worker");

        worker.start();

        // Let the worker execute for approximately one second.
        Thread.sleep(1000);

        // Main thread updates the shared flag to signal the worker to stop.
        running = false;

        // Wait for the worker to finish.
        worker.join();

        System.out.println("Main thread finished.");

    }
}
