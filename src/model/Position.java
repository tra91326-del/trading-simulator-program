package model;

public class Position {

    private Stock stock;
    private int quantity;
    private double averagePrice;

    public Position() {
    }

    public Position(Stock stock, int quantity, double averagePrice) {
        this.stock = stock;
        this.quantity = quantity;
        this.averagePrice = averagePrice;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public void setAveragePrice(double averagePrice) {
        this.averagePrice = averagePrice;
    }

    public double getCurrentValue() {
        return quantity * stock.getCurrentPrice();
    }

    public double getCostValue() {
        return quantity * averagePrice;
    }

    public double getProfitLoss() {
        return getCurrentValue() - getCostValue();
    }

    @Override
    public String toString() {
        return "Stock ID      : " + stock.getStockId() + "\n"
                + "Stock Name    : " + stock.getStockName() + "\n"
                + "Quantity      : " + quantity + "\n"
                + "Average Price : " + averagePrice + "\n"
                + "Current Price : " + stock.getCurrentPrice() + "\n"
                + "Profit/Loss   : " + getProfitLoss();
    }
}