package model;

public abstract class Order {

    private String orderId;
    private Stock stock;
    private int quantity;
    private double price;

    public Order() {
    }

    public Order(String orderId, Stock stock, int quantity, double price) {
        this.orderId = orderId;
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void execute();

    @Override
    public String toString() {
        return "Order ID : " + orderId + "\n"
                + "Stock ID : " + stock.getStockId() + "\n"
                + "Stock Name : " + stock.getStockName() + "\n"
                + "Quantity : " + quantity + "\n"
                + "Price : " + price;
    }
}