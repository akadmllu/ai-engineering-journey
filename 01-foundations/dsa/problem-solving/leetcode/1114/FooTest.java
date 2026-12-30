class Foo {

    // Shared lock
    private final Object lock = new Object();

    // Shared state
    private int stage = 1;

    public Foo() {

    }

    public void first(Runnable printFirst) throws InterruptedException {
        synchronized (lock) {
            while(stage != 1) {
                lock.wait();
            }

            printFirst.run();
            stage = 2;
            lock.notifyAll();;
        }
    }

    public void second(Runnable printSecond) throws InterruptedException {
        synchronized (lock) {
            while(stage != 2) {
                lock.wait();
            }

            printSecond.run();
            stage = 3;
            lock.notifyAll();;
        }
    }

    public void third(Runnable printThird) throws InterruptedException {
        synchronized (lock) {
            while(stage != 3) {
                lock.wait();
            }

            printThird.run();
        }
    }
}

public class FooTest {

    public static void main(String[] args) throws InterruptedException {

        int[] nums = {1, 3, 2};

        Foo foo = new Foo();

        Runnable[] tasks = {
            () -> {
                try {
                    foo.first(() -> System.out.print("first"));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            },
            () -> {
                try {
                    foo.second(() -> System.out.print("second"));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            },
            () -> {
                try {
                    foo.third(() -> System.out.print("third"));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread[] threads = new Thread[3];

        for (int i = 0; i < nums.length; i++) {
            threads[i] = new Thread(tasks[nums[i] - 1]);
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
    }
}
