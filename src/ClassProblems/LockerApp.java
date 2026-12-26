package ClassProblems;

// Encapsulation
class Locker {

    private int money = 50000;

    // Deposit money
    public void deposit(int amount) {
        if (amount > 0) {
            money = money + amount;
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw(int amount) {
        if (amount > 0 && amount <= money) {
            money = money - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal.");
        }
    }

    // Check balance
    public int checkBalance() {
        return money;
    }
}

public class LockerApp {

    public static void main(String[] args) {

        Locker l = new Locker();

        System.out.println("Balance before deposit: " + l.checkBalance());

        l.deposit(5000);
        System.out.println("Balance after deposit: " + l.checkBalance());

        l.withdraw(500);
        System.out.println("Final balance: " + l.checkBalance());
    }
}