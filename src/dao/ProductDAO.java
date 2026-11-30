
package dao;

import java.sql.*;
import util.DBConnection;

public class ProductDAO {

    // 1. Add Product
    public void addProduct(int id, String name, String category,
                           double price, int stock, String supplier) {

        String sql = """
            INSERT INTO products
            (product_id, product_name, category, price,
             stock_quantity, supplier)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, stock);
            ps.setString(6, supplier);

            if (ps.executeUpdate() > 0) {
                System.out.println("Product Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error Adding Product!");
            e.printStackTrace();
        }
    }

    // 2. Display All Products
    public void displayProducts() {

        String sql = "SELECT * FROM products ORDER BY product_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== PRODUCT LIST ==========");

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stock_quantity"));
                System.out.println("Supplier: " + rs.getString("supplier"));
                System.out.println("----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error Displaying Products!");
            e.printStackTrace();
        }
    }

    // 3. Search Product
    public void searchProduct(int id) {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n========== PRODUCT DETAILS ==========");
                    System.out.println("Product ID: " + rs.getInt("product_id"));
                    System.out.println("Name: " + rs.getString("product_name"));
                    System.out.println("Category: " + rs.getString("category"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Stock: " + rs.getInt("stock_quantity"));
                    System.out.println("Supplier: " + rs.getString("supplier"));
                } else {
                    System.out.println("Product Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error Searching Product!");
            e.printStackTrace();
        }
    }

    // 4. Update Product
    public void updateProduct(int id, String name, String category,
                              double price, String supplier) {

        String sql = """
            UPDATE products
            SET product_name = ?, category = ?,
                price = ?, supplier = ?
            WHERE product_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, category);
            ps.setDouble(3, price);
            ps.setString(4, supplier);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error Updating Product!");
            e.printStackTrace();
        }
    }

    // 5. Delete Product
    public void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Cannot Delete Product!");
            System.out.println("This product may be linked to previous sales.");
            e.printStackTrace();
        }
    }
}
