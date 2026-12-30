public class ThreadLifecycleDemo {

    public static void main(String[] args) throws InterruptedException {

        /*
         * Define a task that makes the worker thread sleep for 3 seconds.
         *
         * During sleep, the worker thread enters TIMED_WAITING state.
         */
        Runnable task = () -> {
            try {
                Thread.sleep(3000);
            }
            catch (InterruptedException e) {
                // Restore the interrupt status if the thread is interrupted.
                Thread.currentThread().interrupt();
            }
        };

        // Create the thread. Its initial state is NEW.
        Thread t1 = new Thread(task);

        // State 1: NEW — thread is created but start() has not been called.
        System.out.println("Before start: " + t1.getState());

        // Start the worker thread. It moves from NEW to RUNNABLE.
        t1.start();

        // State 2: Usually RUNNABLE, but thread scheduling is not guaranteed.
        System.out.println("After start: " + t1.getState());

        // Pause the main thread for 300 ms, giving the worker time to start sleeping.
        Thread.sleep(300);

        // State 3: Expected TIMED_WAITING because the worker is sleeping.
        System.out.println("While Sleeping: " + t1.getState());

        /*
         * Wait for the worker thread for a maximum of 1000 ms.
         *
         * This does not guarantee that the worker has completed.
         * The worker's sleep duration is 3000 ms.
         */
        t1.join(1000);

        // State 4: Usually TIMED_WAITING because the worker is still sleeping.
        System.out.println("After completion: " + t1.getState());
    }
}