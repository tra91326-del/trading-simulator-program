package model;

public class BuyOrder extends Order {


    public BuyOrder(String orderId, Stock stock, int quantity, double price) {
        super(orderId, stock, quantity, price);
    }

    @Override
    public void execute() {
        System.out.println("Buy Order Completed Successfully.");
    }

    @Override
    public String toString() {
        return "Order Type : BUY\n" + super.toString();
    }

}