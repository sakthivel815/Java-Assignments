package multithread;

class BankAccount {
    int balance = 5000;
    
    synchronized void withdraw(int amount) {

        System.out.println(
            Thread.currentThread().getName()
            + " is trying to withdraw " + amount
        );
        if (balance >= amount) {

            System.out.println("Withdrawal successful");
            balance = balance - amount;
            System.out.println("Remaining balance: " + balance);

        } else {
            System.out.println("Insufficient balance");

        }
    }
}

public class BankSynchronization {
    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();
        // Thread 1
        Thread t1 = new Thread(() -> {
            account.withdraw(4000);
        },"Thread 1");

        // Thread 2
        Thread t2 = new Thread(() -> {
            account.withdraw(4000);
        },"Thread 2");

        t1.start();
        t2.start();
        
        t1.join();
        t2.join();

        System.out.println("Final balance: " + account.balance);

    }
}

