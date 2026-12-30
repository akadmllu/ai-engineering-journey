/*
 * Another way to create a thread is by implementing Runnable.
 *
 * Runnable represents the task, while Thread represents
 * the thread that executes that task.
 */
class MyTask implements Runnable {

    @Override
    public void run() {
        // Contains the task that the worker thread will execute.
        System.out.println("Task is running.");
    }
}

public class RunnableDemo {

    public static void main(String[] args) {

        // Create the task. No thread is started at this point.
        MyTask task = new MyTask();

        // Create a Thread and associate it with the Runnable task.
        Thread t = new Thread(task);

        // Start a new thread, which will execute task.run().
        t.start();
    }
}