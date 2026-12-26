package OOPS.problem3;

import java.time.LocalDateTime;

public class CompanyShares {

    private final String stockSymbol;
    private int numberOfShares;
    private final double sharePrice;
    private LocalDateTime transactionDateTime;

    // Initialize company share details
    public CompanyShares(String stockSymbol,
                         int numberOfShares,
                         double sharePrice,
                         LocalDateTime transactionDateTime) {

        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
        this.transactionDateTime = transactionDateTime;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public double getSharePrice() {
        return sharePrice;
    }

    public LocalDateTime getTransactionDateTime() {
        return transactionDateTime;
    }

    // Update number of shares after buying or selling
    public void setNumberOfShares(int numberOfShares) {

        this.numberOfShares = numberOfShares;
        this.transactionDateTime = LocalDateTime.now();
    }

    // Calculate total value of company shares
    public double calculateValue() {

        return numberOfShares * sharePrice;
    }
}