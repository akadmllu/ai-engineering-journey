import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccountLock {
    private int balance = 1000;

    // Explicit lock used to protect shared balance updates.
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName() + " attempting withdrawal: " + amount);

        // Acquire the lock before accessing the shared balance.
        lock.lock();
        
        try {
            if (balance >= amount) {
                System.out.println(Thread.currentThread().getName() + " processing withdrawal");

                balance -= amount;

                System.out.println("Remaining balance: " + balance);
            }
            else {
                System.out.println(Thread.currentThread().getName() + " insufficient balance");
            }
        }
        finally {
            // Always release the lock, even if an exception occurs.
            lock.unlock();
        }
    }

    public int getBalance() {
        return balance;
    }
}
