
package dao;

import java.sql.*;
import util.DBConnection;

public class SalesReportDAO {

    // 1. Display all sales
    public void displayAllSales() {

        String sql = """
            SELECT s.sale_id,
                   c.customer_name,
                   s.sale_date,
                   s.total_amount,
                   s.payment_mode
            FROM sales s
            LEFT JOIN customers c
            ON s.customer_id = c.customer_id
            ORDER BY s.sale_id DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== SALES HISTORY ==========");

            while (rs.next()) {
                System.out.println("Sale ID: " + rs.getInt("sale_id"));
                System.out.println("Customer: " + rs.getString("customer_name"));
                System.out.println("Date: " + rs.getDate("sale_date"));
                System.out.println("Amount: Rs. " + rs.getDouble("total_amount"));
                System.out.println("Payment: " + rs.getString("payment_mode"));
                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying sales!");
            e.printStackTrace();
        }
    }

    // 2. Search sale by ID
    public void searchSaleById(int saleId) {

        String sql = """
            SELECT s.sale_id,
                   c.customer_name,
                   s.sale_date,
                   s.total_amount,
                   s.payment_mode
            FROM sales s
            LEFT JOIN customers c
            ON s.customer_id = c.customer_id
            WHERE s.sale_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, saleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n========== SALE DETAILS ==========");
                    System.out.println("Sale ID: " + rs.getInt("sale_id"));
                    System.out.println("Customer: " + rs.getString("customer_name"));
                    System.out.println("Date: " + rs.getDate("sale_date"));
                    System.out.println("Amount: Rs. " + rs.getDouble("total_amount"));
                    System.out.println("Payment: " + rs.getString("payment_mode"));
                } else {
                    System.out.println("Sale ID not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching sale!");
            e.printStackTrace();
        }
    }

    // 3. Calculate total revenue
    public void displayTotalRevenue() {

        String sql = "SELECT COALESCE(SUM(total_amount), 0) AS revenue FROM sales";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n========== TOTAL REVENUE ==========");
                System.out.println("Total Revenue: Rs. " + rs.getDouble("revenue"));
            }

        } catch (SQLException e) {
            System.out.println("Error calculating revenue!");
            e.printStackTrace();
        }
    }

    // 4. Display best-selling products
    public void displayBestSellingProducts() {

        String sql = """
            SELECT p.product_id,
                   p.product_name,
                   SUM(si.quantity) AS total_sold,
                   SUM(si.subtotal) AS total_sales
            FROM sale_items si
            JOIN products p
            ON si.product_id = p.product_id
            GROUP BY p.product_id, p.product_name
            ORDER BY total_sold DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== BEST SELLING PRODUCTS ==========");

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product: " + rs.getString("product_name"));
                System.out.println("Quantity Sold: " + rs.getInt("total_sold"));
                System.out.println("Total Sales: Rs. " + rs.getDouble("total_sales"));
                System.out.println("-------------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying best-selling products!");
            e.printStackTrace();
        }
    }
}
