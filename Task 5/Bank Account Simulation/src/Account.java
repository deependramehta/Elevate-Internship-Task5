// Account.java
import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountHolder;
    private double balance;
    private List<String> transactions;

    // Constructor
    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account Opened with balance: " + initialBalance);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount);
        } else {
            transactions.add("Failed deposit attempted: " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: " + amount);
        } else {
            transactions.add("Failed withdrawal attempted: " + amount);
        }
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Get transaction history
    public List<String> getTransactions() {
        return transactions;
    }
}
