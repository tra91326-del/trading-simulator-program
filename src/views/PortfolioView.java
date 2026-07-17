package views;

import model.Portfolio;

public class PortfolioView {

    public void displayPortfolio(Portfolio portfolio) {

        System.out.println();
        System.out.println("========== Portfolio ==========");
        System.out.println();

        if (portfolio.getPositions().isEmpty()) {
            System.out.println("Your portfolio is empty.");
            return;
        }

        System.out.println(portfolio);

    }

}