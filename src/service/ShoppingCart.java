
package service;

import java.util.ArrayList;
import java.util.List;
import model.CartItem;

public class ShoppingCart {

    private List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
        System.out.println("Product added successfully!");
    }

    public void displayCart() {
        System.out.println("\n========== SHOPPING CART ==========");

        for (CartItem item : items) {
            item.displayItem();
        }

        System.out.println("===================================");
    }

    public double calculateTotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
