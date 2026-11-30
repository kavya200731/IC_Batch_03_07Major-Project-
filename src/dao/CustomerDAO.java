
package dao;

import java.sql.*;
import model.Customer;
import util.DBConnection;

public class CustomerDAO {

    // 1. Add Customer
    public void addCustomer(Customer customer) {

        String sql = """
            INSERT INTO customers
            (customer_id, customer_name, phone, email, city)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getEmail());
            ps.setString(5, customer.getCity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error Adding Customer!");
            e.printStackTrace();
        }
    }

    // 2. Display All Customers
    public void displayCustomers() {

        String sql = "SELECT * FROM customers ORDER BY customer_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== CUSTOMER LIST ==========");

            while (rs.next()) {
                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Name: " + rs.getString("customer_name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("City: " + rs.getString("city"));
                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error Displaying Customers!");
            e.printStackTrace();
        }
    }

    // 3. Search Customer
    public void searchCustomer(int customerId) {

        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n========== CUSTOMER DETAILS ==========");
                    System.out.println("Customer ID: " + rs.getInt("customer_id"));
                    System.out.println("Name: " + rs.getString("customer_name"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("City: " + rs.getString("city"));
                } else {
                    System.out.println("Customer Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error Searching Customer!");
            e.printStackTrace();
        }
    }

    // 4. Update Customer
    public void updateCustomer(Customer customer) {

        String sql = """
            UPDATE customers
            SET customer_name = ?, phone = ?, email = ?, city = ?
            WHERE customer_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());
            ps.setInt(5, customer.getCustomerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully!");
            } else {
                System.out.println("Customer ID Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error Updating Customer!");
            e.printStackTrace();
        }
    }
}
