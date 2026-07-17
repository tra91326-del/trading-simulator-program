package model;

public class SellOrder extends Order {

    public SellOrder() {
    }

    public SellOrder(String orderId, Stock stock, int quantity, double price) {
        super(orderId, stock, quantity, price);
    }

    @Override
    public void execute() {
        System.out.println("Sell Order Completed Successfully.");
    }

    @Override
    public String toString() {
        return "Order Type : SELL\n" + super.toString();
    }

}