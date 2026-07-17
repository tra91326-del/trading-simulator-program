package views;

import utils.InputHelper;

public class MainMenuView {

    public void displayMainMenu() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("      Trading Simulator System");
        System.out.println("======================================");
        System.out.println("1. View Market");
        System.out.println("2. Buy Stock");
        System.out.println("3. Sell Stock");
        System.out.println("4. View Portfolio");
        System.out.println("5. View Order History");
        System.out.println("6. Update Market Price");
        System.out.println("0. Exit");
        System.out.println("======================================");

    }

    public int getUserChoice() {
        return InputHelper.readInt("Enter your choice : ");
    }

}