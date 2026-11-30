
package dao;

import java.sql.*;
import java.util.*;
import util.DBConnection;

public class InventoryDAO {

    // 1. Display all products
    public void displayProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== PRODUCT INVENTORY ==========");

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: Rs. " + rs.getDouble("price"));
                System.out.println("Available Stock: " + rs.getInt("stock_quantity"));
                System.out.println("Supplier: " + rs.getString("supplier"));
                System.out.println("---------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying products!");
            e.printStackTrace();
        }
    }

    // 2. Update stock quantity
    public void updateStock(int productId, int quantity) {

        String sql = """
            UPDATE products
            SET stock_quantity = stock_quantity + ?
            WHERE product_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Stock Updated Successfully!");

                String historySQL = """
                    INSERT INTO stock_history
                    (product_id, change_type, quantity)
                    VALUES (?, ?, ?)
                    """;

                try (PreparedStatement history =
                         con.prepareStatement(historySQL)) {

                    history.setInt(1, productId);
                    history.setString(2, "RESTOCK");
                    history.setInt(3, quantity);

                    history.executeUpdate();
                }

            } else {
                System.out.println("Product ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating stock!");
            e.printStackTrace();
        }
    }

    // 3. Display low-stock products
    public void displayLowStockProducts() {

        String sql = """
            SELECT * FROM products
            WHERE stock_quantity <= 5
            ORDER BY stock_quantity
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== LOW STOCK PRODUCTS ==========");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product: " + rs.getString("product_name"));
                System.out.println("Available Stock: " + rs.getInt("stock_quantity"));
                System.out.println("----------------------------------------");
            }

            if (!found) {
                System.out.println("No Low Stock Products Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error checking stock!");
            e.printStackTrace();
        }
    }

    // 4. Display stock history
    public void displayStockHistory() {

        String sql = """
            SELECT h.history_id, p.product_name,
                   h.change_type, h.quantity, h.change_date
            FROM stock_history h
            JOIN products p
            ON h.product_id = p.product_id
            ORDER BY h.history_id DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== STOCK HISTORY ==========");

            while (rs.next()) {
                System.out.println("History ID: " + rs.getInt("history_id"));
                System.out.println("Product: " + rs.getString("product_name"));
                System.out.println("Change Type: " + rs.getString("change_type"));
                System.out.println("Quantity Changed: " + rs.getInt("quantity"));
                System.out.println("Date: " + rs.getDate("change_date"));
                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying stock history!");
            e.printStackTrace();
        }
    }

    public Product getProductById(int id) {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"),
                        rs.getString("supplier")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
