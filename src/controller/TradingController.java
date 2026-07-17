package controller;

import model.BuyOrder;
import model.SellOrder;
import model.Stock;
import service.OrderService;
import service.PortfolioService;
import service.StockService;
import views.MainMenuView;
import views.OrderView;
import views.PortfolioView;
import views.StockView;

import java.util.List;

public class TradingController {

    private MainMenuView mainMenuView;
    private StockView stockView;
    private PortfolioView portfolioView;
    private OrderView orderView;

    private StockService stockService;
    private PortfolioService portfolioService;
    private OrderService orderService;

    public TradingController() {


        mainMenuView = new MainMenuView();
        stockView = new StockView();
        portfolioView = new PortfolioView();
        orderView = new OrderView();

        stockService = new StockService();
        portfolioService = new PortfolioService();
        orderService = new OrderService(portfolioService);

        loadSampleStocksData();


    }

    public void start() {

        boolean running = true;

        while (running) {

            mainMenuView.displayMainMenu();

            int choice = mainMenuView.getUserChoice();

            switch (choice) {

                case 1:
                    viewMarket();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    viewOrderHistory();
                    break;

                case 6:
                    updateMarketPrice();
                    break;

                case 0:
                    running = false;
                    System.out.println();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println();
                    System.out.println("Invalid Choice!");

            }

        }

    }

    private void viewMarket() {
        List<Stock> stocks = stockService.getAllStocks();
        stockView.displayStocks(stocks);
    }

    private void buyStock() {

        viewMarket();

        String stockId = stockView.inputStockId();

        Stock stock = stockService.searchStockById(stockId);

        if (stock == null) {
            System.out.println();
            System.out.println("Stock not found.");
            return;
        }

        int quantity = stockView.inputQuantity();

        BuyOrder buyOrder = new BuyOrder(
                //order id generate
                "O" + (orderService.getAllOrders().size() + 1),
                stock,
                quantity,
                stock.getCurrentPrice()
        );

        orderService.buyStock(buyOrder);


    }

    private void sellStock() {

        viewMarket();

        String stockId = stockView.inputStockId();

        Stock stock = stockService.searchStockById(stockId);

        if (stock == null) {
            System.out.println();
            System.out.println("Stock not found.");
            return;
        }

        int quantity = stockView.inputQuantity();

        SellOrder sellOrder = new SellOrder(
                "O" + (orderService.getAllOrders().size() + 1),
                stock,
                quantity,
                stock.getCurrentPrice()
        );



        boolean success = orderService.sellStock(sellOrder);

        if (!success) {

            System.out.println();
            System.out.println("Sell Order Failed.");
        }


    }

    private void viewPortfolio() {

        portfolioView.displayPortfolio(
                portfolioService.getPortfolio()
        );


    }

    private void viewOrderHistory() {

        orderView.displayOrders(
                orderService.getAllOrders()
        );

    }

    private void updateMarketPrice() {

        viewMarket();

        String stockId = stockView.inputStockId();

        Stock stock = stockService.searchStockById(stockId);

        if (stock == null) {
            System.out.println();
            System.out.println("Stock not found.");
            return;
        }

        double newPrice = stockView.inputPrice();

        boolean success = stockService.updatePrice(stockId, newPrice);

        if (success) {
            System.out.println();
            System.out.println("Market Price Updated Successfully.");
        } else {
            System.out.println();
            System.out.println("Update Failed.");
        }

    }


    // sample data for stock
    private void loadSampleStocksData() {

        stockService.addStock(new Stock("S001", "Apple", 150));
        stockService.addStock(new Stock("S002", "Tesla", 320));
        stockService.addStock(new Stock("S003", "Google", 180));
        stockService.addStock(new Stock("S004", "Microsoft", 290));
        stockService.addStock(new Stock("S005", "Amazon", 210));

    }

}