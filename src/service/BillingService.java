package service;

import java.util.List;
import model.CartItem;

public class BillingService {

    public void generateBill(List<CartItem> items) {

        if (items == null || items.isEmpty()) {
            System.out.println("Cart is Empty!");
            return;
        }

        System.out.println("\n========== CUSTOMER BILL ==========");

        System.out.printf("%-20s %-10s %-10s %-10s%n",
                "Product", "Price", "Quantity", "Subtotal");

        double total = 0;

        for (CartItem item : items) {

            String name = item.getProduct().getProductName();
            double price = item.getProduct().getPrice();
            int quantity = item.getQuantity();
            double subtotal = item.getSubtotal();

            System.out.printf("%-20s %-10.2f %-10d %-10.2f%n",
                    name, price, quantity, subtotal);

            total += subtotal;
        }

        System.out.println("---------------------------------------------");
        System.out.printf("Total Amount: Rs. %.2f%n", total);
        System.out.println("=============================================");
    }
}