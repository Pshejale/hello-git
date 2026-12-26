package OOPS.problem3;

import java.util.Scanner;

public class StockAccountTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String filename = "stockAccount.txt";

        StockAccount account = new StockAccount(filename);

        while (true) {

            System.out.println("\nStock Account Menu");
            System.out.println("1. Buy Shares");
            System.out.println("2. Sell Shares");
            System.out.println("3. Display Account Value");
            System.out.println("4. Print Stock Report");
            System.out.println("5. Save Account");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next();

                    System.out.print("Enter number of shares: ");
                    int buyAmount = sc.nextInt();

                    account.buy(buyAmount, buySymbol);
                    break;

                case 2:

                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next();

                    System.out.print("Enter number of shares: ");
                    int sellAmount = sc.nextInt();

                    account.sell(sellAmount, sellSymbol);
                    break;

                case 3:

                    System.out.printf("Total Account Value: Rs %.2f%n",
                            account.valueOf());
                    break;

                case 4:

                    account.printReport();
                    break;

                case 5:

                    account.save(filename);
                    break;

                case 6:

                    account.save(filename);

                    System.out.println("Exiting Stock Account.");

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}