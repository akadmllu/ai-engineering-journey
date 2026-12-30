public class BankAccount {

    // Shared balance accessed by multiple threads.
    private int balance = 1000;

    public void withdraw(int amount) {

        // Display which thread is attempting the withdrawal.
        System.out.println(Thread.currentThread().getName()
                + " attempting withdrawal: " + amount);

        /*
         * Synchronize access to the account object.
         *
         * Only one thread at a time can execute this block
         * for the same BankAccount instance.
         *
         * Both the balance check and deduction must be inside
         * the synchronized block to prevent race conditions.
         */
        synchronized(this) {

            if (balance >= amount) {

                System.out.println(Thread.currentThread().getName()
                        + " processing withdrawal");

                // Deduct the amount from the account balance.
                balance -= amount;

                System.out.println("Remaining balance: " + balance);
            }
            else {
                // Reject the withdrawal if funds are insufficient.
                System.out.println(Thread.currentThread().getName()
                        + " insufficient balance");
            }
        }

        // The lock on this account is automatically released
        // when execution exits the synchronized block.
    }

    /*
     * Returns the current balance.
     *
     * This getter is not synchronized. In our demo, main()
     * calls it after both worker threads have completed using join().
     */
    public int getBalance() {
        return balance;
    }
}