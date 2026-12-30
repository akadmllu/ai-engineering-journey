public class LambdaThreadDemo {

    public static void main(String[] args) {

        /*
         * Runnable is a functional interface with a single
         * abstract method: run().
         *
         * A lambda expression provides its implementation,
         * avoiding the need to create a separate Runnable class.
         */
        Runnable task = () -> System.out.println("Task running: "
            + Thread.currentThread().getName());

        // Create a Thread and associate it with the Runnable task.
        Thread t1 = new Thread(task);

        // Start a new thread, which executes the lambda through run().
        t1.start();
    }
}