package service;

import model.BuyOrder;
import model.Order;
import model.SellOrder;

import java.util.ArrayList;

public class OrderService {

    private ArrayList<Order> orders;
    private PortfolioService portfolioService;

    public OrderService(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
        orders = new ArrayList<>();
    }

    public void buyStock(BuyOrder buyOrder) {

        portfolioService.buyStock(
                buyOrder.getStock(),
                buyOrder.getQuantity(),
                buyOrder.getPrice());

        buyOrder.execute();

        orders.add(buyOrder);
    }

    public boolean sellStock(SellOrder sellOrder) {

        boolean success = portfolioService.sellStock(
                sellOrder.getStock().getStockId(),
                sellOrder.getQuantity());

        if (!success) {
            return false;
        }

        sellOrder.execute();

        orders.add(sellOrder);

        return true;
    }

    public ArrayList<Order> getAllOrders() {
        return orders;
    }

}