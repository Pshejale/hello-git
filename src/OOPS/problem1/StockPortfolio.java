package OOPS.problem1;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class StockPortfolio {

    // Maintain a list of stocks
    private final ArrayList<Stock> stocks =
            new ArrayList<>();

    // Add stock to the portfolio
    public void addStock(Stock stock) {

        stocks.add(stock);
    }

    // Read stock details from input file
    public void readStocks(String filename)
            throws FileNotFoundException {

        try (Scanner sc = new Scanner(new File(filename))) {

            int numberOfStocks = sc.nextInt();

            for (int i = 0; i < numberOfStocks; i++) {

                String stockName = sc.next();
                int numberOfShares = sc.nextInt();
                double sharePrice = sc.nextDouble();

                Stock stock = new Stock(
                        stockName,
                        numberOfShares,
                        sharePrice);

                addStock(stock);
            }
        }
    }

    // Calculate the total portfolio value
    public double calculatePortfolioValue() {

        double totalValue = 0;

        for (Stock stock : stocks) {

            totalValue += stock.calculateStockValue();
        }

        return totalValue;
    }

    // Display stock report
    public void printReport() {

        System.out.println("\nStock Portfolio Report");

        System.out.printf("%-15s %-10s %-15s %-15s%n",
                "Stock Name", "Shares", "Share Price", "Value");

        for (Stock stock : stocks) {

            System.out.printf("%-15s %-10d %-15.2f %-15.2f%n",
                    stock.getStockName(),
                    stock.getNumberOfShares(),
                    stock.getSharePrice(),
                    stock.calculateStockValue());
        }

        System.out.printf("\nTotal Portfolio Value: Rs %.2f%n",
                calculatePortfolioValue());
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockPortfolio portfolio = new StockPortfolio();

        System.out.print("Enter stock input filename: ");
        String filename = sc.nextLine();

        try {

            portfolio.readStocks(filename);
            portfolio.printReport();

        } catch (FileNotFoundException e) {

            System.out.println("Stock input file not found.");

        } catch (RuntimeException e) {

            System.out.println("Invalid stock input: "
                    + e.getMessage());
        }

        sc.close();
    }
}