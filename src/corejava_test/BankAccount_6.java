package corejava_test;

class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    
    void deposit(double amount) {

        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccount_6 {
    public static void main(String[] args) {

        BankAccount obj = new BankAccount(101, "Sakthivel", 5000);

        obj.deposit(2000);
        obj.displayBalance();
    }
}

