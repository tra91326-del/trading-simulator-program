package service;

import model.Stock;

import java.util.ArrayList;

public class StockService {

    private ArrayList<Stock> stocks;

    public StockService() {
        stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public ArrayList<Stock> getAllStocks() {
        return stocks;
    }

    public Stock searchStockById(String stockId) {

        for (Stock stock : stocks) {

            if (stock.getStockId().equals(stockId)) {
                return stock;
            }

        }

        return null;
    }

    public boolean updatePrice(String stockId, double newPrice) {

        Stock stock = searchStockById(stockId);

        if (stock == null) {
            return false;
        }

        stock.setCurrentPrice(newPrice);
        return true;
    }

}