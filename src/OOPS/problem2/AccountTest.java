package OOPS.problem2;

import java.util.Scanner;

public class AccountTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial account balance: Rs ");
        double initialBalance = sc.nextDouble();

        if (!Double.isFinite(initialBalance) ||
                initialBalance < 0) {

            System.out.println("Invalid initial balance.");
            sc.close();
            return;
        }

        Account account = new Account(initialBalance);

        while (true) {

            System.out.println("\nBank Account Menu");
            System.out.println("1. Credit");
            System.out.println("2. Debit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter credit amount: Rs ");
                    double creditAmount = sc.nextDouble();

                    account.credit(creditAmount);
                    break;

                case 2:

                    System.out.print("Enter debit amount: Rs ");
                    double debitAmount = sc.nextDouble();

                    account.debit(debitAmount);
                    break;

                case 3:

                    System.out.printf("Current Balance: Rs %.2f%n",
                            account.getBalance());
                    break;

                case 4:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}
