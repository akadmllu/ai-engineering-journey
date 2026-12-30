/*
 * One way to create a thread in Java is by extending
 * the Thread class and overriding its run() method.
 */
class MyThread extends Thread {

    @Override
    public void run() {
        // This method contains the task executed by the new thread.
        System.out.println("Task is running.");
    }
}

public class ThreadDemo {

    public static void main(String[] args) {

        // Create a thread object.
        // Its state is NEW until start() is called.
        MyThread t1 = new MyThread();

        // Start a new thread. The JVM will execute the run() method.
        t1.start();
    }
}