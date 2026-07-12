package model;

public class Stock {

    private String stockId;
    private String stockName;
    private double currentPrice;

    public Stock() {
    }

    public Stock(String stockId, String stockName, double currentPrice) {
        this.stockId = stockId;
        this.stockName = stockName;
        this.currentPrice = currentPrice;
    }

    public String getStockId() {
        return stockId;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    @Override
    public String toString() {
        return String.format(
                "%-8s %-15s %.2f",
                stockId,
                stockName,
                currentPrice
        );
    }
}