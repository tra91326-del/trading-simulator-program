package service;

import model.Portfolio;
import model.Position;
import model.Stock;

public class PortfolioService {

    private Portfolio portfolio;

    public PortfolioService() {
        portfolio = new Portfolio();
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public Position searchPositionByStockId(String stockId) {

        for (Position position : portfolio.getPositions()) {

            if (position.getStock().getStockId().equals(stockId)) {
                return position;
            }

        }

        return null;
    }

    public void buyStock(Stock stock, int quantity, double price) {

        Position position = searchPositionByStockId(stock.getStockId());

        if (position == null) {

            Position newPosition =
                    new Position(stock, quantity, price);

            portfolio.addPosition(newPosition);

        } else {

            int totalQuantity =
                    position.getQuantity() + quantity;

            double totalCost =
                    (position.getAveragePrice() * position.getQuantity())
                            + (price * quantity);

            position.setQuantity(totalQuantity);

            position.setAveragePrice(totalCost / totalQuantity);

        }

    }

    public boolean sellStock(String stockId, int quantity) {

        Position position = searchPositionByStockId(stockId);

        if (position == null) {
            return false;
        }

        if (position.getQuantity() < quantity) {
            return false;
        }

        position.setQuantity(position.getQuantity() - quantity);

        if (position.getQuantity() == 0) {
            portfolio.removePosition(position);
        }

        return true;
    }

}