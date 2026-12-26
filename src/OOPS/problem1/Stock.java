package OOPS.problem1;

public class Stock {

    private final String stockName;
    private final int numberOfShares;
    private final double sharePrice;

    // Initialize stock details
    public Stock(String stockName,
                 int numberOfShares,
                 double sharePrice) {

        if (numberOfShares < 0 ||
                !Double.isFinite(sharePrice) || sharePrice < 0) {
            throw new IllegalArgumentException(
                    "Invalid stock details");
        }

        this.stockName = stockName;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }

    public String getStockName() {
        return stockName;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public double getSharePrice() {
        return sharePrice;
    }

    // Calculate the total value of individual stock
    public double calculateStockValue() {

        return numberOfShares * sharePrice;
    }
}