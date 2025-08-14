// Main.java
public class Main {
    public static void main(String[] args) {
        Account account = new Account("Alice", 5000.0);

        account.deposit(1500.0);
        account.withdraw(2000.0);
        account.withdraw(10000.0); // Should fail

        System.out.println("Current Balance: " + account.getBalance());

        System.out.println("\nTransaction History:");
        for (String tx : account.getTransactions()) {
            System.out.println(tx);
        }
    }
}
