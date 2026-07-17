package views;

import model.Order;

import java.util.ArrayList;

public class OrderView {

    public void displayOrders(ArrayList<Order> orders) {

        System.out.println();
        System.out.println("========== Order History ==========");
        System.out.println();

        if (orders.isEmpty()) {
            System.out.println("No order history found.");
            return;
        }



        for (Order order : orders) {

            System.out.println(order);
            System.out.println("--------------------------------");




        }

    }

}