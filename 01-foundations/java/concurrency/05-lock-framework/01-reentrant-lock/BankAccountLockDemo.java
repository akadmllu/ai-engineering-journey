public class BankAccountLockDemo {
    public static void main(String[] args) throws InterruptedException{
        
        BankAccountLock account = new BankAccountLock();

        Thread t1 = new Thread(() -> account.withdraw(700), "Thread-1");
        Thread t2 = new Thread(() -> account.withdraw(500), "Thread-2");

        t1.start();
        t2.start();

        // Wait for both withdrawal to finish.
        t1.join();
        t2.join();

        System.out.println("Final balance: " + account.getBalance());
    }
}
