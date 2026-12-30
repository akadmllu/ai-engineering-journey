public class BankAccountDemo {

    public static void main(String[] args) throws InterruptedException {

        /*
         * Create a shared BankAccount object.
         *
         * Both worker threads will access this same object,
         * so they will compete for the same intrinsic lock
         * inside the withdraw() method.
         */
        BankAccount account = new BankAccount();

        // Create two threads that attempt different withdrawals.
        Thread t1 = new Thread(() -> account.withdraw(700), "Thread-1");
        Thread t2 = new Thread(() -> account.withdraw(500), "Thread-2");

        // Start both threads. Their execution order is not guaranteed.
        t1.start();
        t2.start();

        /*
         * Wait for both worker threads to finish.
         *
         * join() prevents main from printing the final balance
         * before both withdrawal operations have completed.
         */
        t1.join();
        t2.join();

        // Print the final balance after both withdrawals are complete.
        System.out.println("Final Balance: " + account.getBalance());
    }
}