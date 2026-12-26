package OOPS.problem2;

public class Account {

    private double balance;

    // Initialize account balance
    public Account(double balance) {

        if (!Double.isFinite(balance) || balance < 0) {

            throw new IllegalArgumentException(
                    "Initial balance cannot be invalid or negative");
        }

        this.balance = balance;
    }

    // Deposit money into account
    public void credit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {

            System.out.println("Invalid credit amount.");
            return;
        }

        balance += amount;

        System.out.println("Amount credited successfully.");
    }

    // Withdraw money from account
    public void debit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {

            System.out.println("Invalid debit amount.");
            return;
        }

        // Check whether debit amount exceeds balance
        if (amount > balance) {

            System.out.println(
                    "Debit amount exceeded account balance.");

        } else {

            balance -= amount;

            System.out.println("Amount debited successfully.");
        }
    }

    // Retrieve current account balance
    public double getBalance() {

        return balance;
    }
}