public class ThreadExercise {

    public static void main(String[] args) {

        /*
         * Define a task using a lambda expression.
         *
         * Runnable is a functional interface, so we can
         * implement its run() method directly using a lambda.
         *
         * Thread.currentThread().getName() returns the name
         * of the thread currently executing this task.
         */
        Runnable task = () -> System.out.println("Hello from worker thread. "
            + "Thread Name: " + Thread.currentThread().getName());

        // Create a Thread and associate it with the task.
        Thread t1 = new Thread(task);

        // Start a new thread to execute the task.
        t1.start();
    }
}