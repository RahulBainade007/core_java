
package multithreding01;

public class Account {

    private int balance = 0;

    public Account(int balance) {
        this.balance = balance;
    }

    public synchronized void withdraw(int amount) {

        while (amount > balance) {

            IO.println("Insufficient balance. Please wait for deposit.");
            IO.println();

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        balance = balance - amount;

        
        IO.println("Amount is being withdrawn: "+amount );
        IO.println("Remaining balance: "+balance);
        IO.println();

        notifyAll();
    }

    public synchronized void deposit(int amount) {

        balance = balance + amount;
         IO.println("Amount is being deposited...");
        IO.println( "Amount deposited: " + balance );
        IO.println();
        

        notifyAll();
    }
}
