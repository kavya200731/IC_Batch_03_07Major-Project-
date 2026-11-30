
package dao;

import java.sql.*;
import java.util.List;

import model.CartItem;
import util.DBConnection;

public class CheckoutDAO {

    public boolean checkout(
            int customerId,
            String paymentMode,
            List<CartItem> items) {

        String saleSQL =
            "INSERT INTO sales (customer_id, total_amount, payment_mode) VALUES (?, ?, ?)";

        String itemSQL =
            "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";

        String stockSQL =
            "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";

        String historySQL =
            "INSERT INTO stock_history (product_id, change_type, quantity) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            con.setAutoCommit(false);

            try {
                double total = 0;

                for (CartItem item : items) {
                    if (item.getQuantity() <= 0) {
                        throw new SQLException("Invalid quantity!");
                    }

                    total += item.getSubtotal();
                }

                int saleId;

                try (PreparedStatement ps = con.prepareStatement(
                        saleSQL, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, customerId);
                    ps.setDouble(2, total);
                    ps.setString(3, paymentMode);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("Sale ID generation failed!");
                        }

                        saleId = rs.getInt(1);
                    }
                }

                for (CartItem item : items) {

                    int productId = item.getProduct().getProductId();
                    int quantity = item.getQuantity();
                    double price = item.getProduct().getPrice();
                    double subtotal = item.getSubtotal();

                    // Insert sale item
                    try (PreparedStatement ps = con.prepareStatement(itemSQL)) {
                        ps.setInt(1, saleId);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);
                        ps.setDouble(4, price);
                        ps.setDouble(5, subtotal);
                        ps.executeUpdate();
                    }

                    // Reduce stock only when sufficient stock exists
                    try (PreparedStatement ps = con.prepareStatement(stockSQL)) {
                        ps.setInt(1, quantity);
                        ps.setInt(2, productId);
                        ps.setInt(3, quantity);

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException(
                                "Insufficient stock for product ID: " + productId
                            );
                        }
                    }

                    // Record stock history
                    try (PreparedStatement ps = con.prepareStatement(historySQL)) {
                        ps.setInt(1, productId);
                        ps.setString(2, "SALE");
                        ps.setInt(3, -quantity);
                        ps.executeUpdate();
                    }
                }

                con.commit();

                System.out.println("Checkout Completed Successfully!");
                System.out.println("Sale ID: " + saleId);
                System.out.println("Total Amount: Rs. " + total);

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println("Checkout Failed! Transaction Rolled Back.");
                System.out.println(e.getMessage());

                return false;

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Database Error During Checkout!");
            e.printStackTrace();
            return false;
        }
    }
}
