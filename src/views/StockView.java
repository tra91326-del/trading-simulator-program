package views;

import model.Stock;
import utils.InputHelper;

import java.util.List;

public class StockView {

    public void displayStocks(List<Stock> stocks) {

        System.out.println();
        System.out.println("========== Market ==========");
        System.out.println();

        if (stocks.isEmpty()) {
            System.out.println("No stocks available.");
            return;
        }

        for (Stock stock : stocks) {
            System.out.println(stock);
            System.out.println("----------------------------");
        }

    }



    public String inputStockId() {
        return InputHelper.readString("Enter Stock ID : ");
    }



    public int inputQuantity() {
        return InputHelper.readInt("Enter Quantity : ");
    }

    public double inputPrice() {
        return InputHelper.readDouble("Enter New Price : ");
    }

}