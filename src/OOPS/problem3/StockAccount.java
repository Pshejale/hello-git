package OOPS.problem3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StockAccount {

    // Maintain company share objects
    private final ArrayList<CompanyShares> companyShares =
            new ArrayList<>();

    // Maintain available stock symbols and prices
    private final HashMap<String, Double> stockPrices =
            new HashMap<>();

    // Create stock account from file
    public StockAccount(String filename) {

        stockPrices.put("TCS", 3500.0);
        stockPrices.put("INFY", 1500.0);
        stockPrices.put("RELIANCE", 2500.0);
        stockPrices.put("WIPRO", 450.0);
        stockPrices.put("HCL", 1600.0);

        loadAccount(filename);
    }

    // Read existing account details
    private void loadAccount(String filename) {

        File file = new File(filename);

        if (!file.exists()) {

            System.out.println("Creating a new stock account.");
            return;
        }

        try (Scanner sc = new Scanner(file)) {

            while (sc.hasNextLine()) {

                String line = sc.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 4) {
                    throw new IllegalArgumentException(
                            "Invalid account record");
                }

                String symbol = data[0];
                int shares = Integer.parseInt(data[1]);
                double price = Double.parseDouble(data[2]);

                LocalDateTime dateTime =
                        LocalDateTime.parse(data[3]);

                if (shares < 0 || !Double.isFinite(price)
                        || price < 0 || findCompany(symbol) != null) {

                    throw new IllegalArgumentException(
                            "Invalid or duplicate company record");
                }

                CompanyShares company = new CompanyShares(
                        symbol, shares, price, dateTime);

                companyShares.add(company);

                stockPrices.put(symbol, price);
            }

            System.out.println("Stock account loaded successfully.");

        } catch (FileNotFoundException e) {

            throw new IllegalStateException(
                    "Unable to read account file.", e);
        }
    }

    // Search company using stock symbol
    private CompanyShares findCompany(String symbol) {

        for (CompanyShares company : companyShares) {

            if (company.getStockSymbol().equalsIgnoreCase(symbol)) {

                return company;
            }
        }

        return null;
    }

    // Calculate total value of stock account
    public double valueOf() {

        double totalValue = 0;

        for (CompanyShares company : companyShares) {

            totalValue += company.calculateValue();
        }

        return totalValue;
    }

    // Buy shares using stock symbol
    public void buy(int amount, String symbol) {

        symbol = symbol.trim().toUpperCase(
                java.util.Locale.ROOT);

        if (amount <= 0) {

            System.out.println("Invalid number of shares.");
            return;
        }

        if (!stockPrices.containsKey(symbol)) {

            System.out.println("Stock symbol not available.");
            return;
        }

        CompanyShares company = findCompany(symbol);

        if (company == null) {

            // Create new company share object
            company = new CompanyShares(
                    symbol,
                    amount,
                    stockPrices.get(symbol),
                    LocalDateTime.now());

            companyShares.add(company);

        } else {

            // Update existing company share object
            if (amount > Integer.MAX_VALUE -
                    company.getNumberOfShares()) {

                System.out.println("Share limit exceeded.");
                return;
            }

            company.setNumberOfShares(
                    company.getNumberOfShares() + amount);
        }

        System.out.println(amount + " shares of "
                + symbol + " purchased successfully.");
    }

    // Sell shares using stock symbol
    public void sell(int amount, String symbol) {

        symbol = symbol.trim().toUpperCase(
                java.util.Locale.ROOT);

        if (amount <= 0) {

            System.out.println("Invalid number of shares.");
            return;
        }

        CompanyShares company = findCompany(symbol);

        if (company == null) {

            System.out.println("Company shares not found.");
            return;
        }

        if (amount > company.getNumberOfShares()) {

            System.out.println("Insufficient shares to sell.");
            return;
        }

        company.setNumberOfShares(
                company.getNumberOfShares() - amount);

        System.out.println(amount + " shares of "
                + symbol + " sold successfully.");
    }

    // Save stock account to file
    public void save(String filename) {

        try (PrintWriter writer = new PrintWriter(filename)) {

            for (CompanyShares company : companyShares) {

                writer.println(
                        company.getStockSymbol() + "," +
                                company.getNumberOfShares() + "," +
                                company.getSharePrice() + "," +
                                company.getTransactionDateTime());
            }

            if (writer.checkError()) {
                System.out.println("Unable to save account.");
            } else {
                System.out.println("Stock account saved successfully.");
            }

        } catch (FileNotFoundException e) {

            System.out.println("Unable to save account.");
        }
    }

    // Display detailed stock report
    public void printReport() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss");

        System.out.println("\nStock Account Report");

        System.out.printf(
                "%-12s %-10s %-12s %-15s %-22s%n",
                "Symbol", "Shares", "Price",
                "Value", "Transaction Time");

        for (CompanyShares company : companyShares) {

            System.out.printf(
                    "%-12s %-10d %-12.2f %-15.2f %-22s%n",
                    company.getStockSymbol(),
                    company.getNumberOfShares(),
                    company.getSharePrice(),
                    company.calculateValue(),
                    company.getTransactionDateTime()
                            .format(formatter));
        }

        System.out.printf("\nTotal Account Value: Rs %.2f%n",
                valueOf());
    }
}
