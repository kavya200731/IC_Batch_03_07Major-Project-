
import java.sql.*;
import java.util.*;

import util.*;
import model.*;
import payment.*;
import service.*;
import dao.*;

public class Main {

    public static void salesReportMenu(Scanner sc) {

        SalesReportDAO report = new SalesReportDAO();

        int choice;

        do {
            System.out.println("\n========== SALES REPORT MENU ==========");
            System.out.println("1. View All Sales");
            System.out.println("2. Search Sale By ID");
            System.out.println("3. Display Total Revenue");
            System.out.println("4. Best Selling Products");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    report.displayAllSales();
                    break;

                case 2:
                    System.out.print("Enter Sale ID: ");
                    int saleId = sc.nextInt();
                    report.searchSaleById(saleId);
                    break;

                case 3:
                    report.displayTotalRevenue();
                    break;

                case 4:
                    report.displayBestSellingProducts();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }


    public static void inventoryMenu(Scanner sc) {

        InventoryDAO inventory = new InventoryDAO();

        int choice;

        do {
            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("1. View All Products");
            System.out.println("2. Add Stock");
            System.out.println("3. View Low Stock Products");
            System.out.println("4. View Stock History");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    inventory.displayProducts();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int productId = sc.nextInt();

                    System.out.print("Enter Quantity to Add: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0) {
                        System.out.println("Quantity must be positive!");
                    } else {
                        inventory.updateStock(productId, quantity);
                    }
                    break;

                case 3:
                    inventory.displayLowStockProducts();
                    break;

                case 4:
                    inventory.displayStockHistory();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }


    public static void customerMenu(Scanner sc) {

        CustomerDAO dao = new CustomerDAO();

        int choice;

        do {
            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("City: ");
                    String city = sc.nextLine();

                    Customer customer = new Customer(
                        id, name, phone, email, city
                    );

                    dao.addCustomer(customer);
                    break;

                case 2:
                    dao.displayCustomers();
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    dao.searchCustomer(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Customer ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("New City: ");
                    String newCity = sc.nextLine();

                    Customer updatedCustomer = new Customer(
                        updateId, newName, newPhone, newEmail, newCity
                    );

                    dao.updateCustomer(updatedCustomer);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }


    public static void productMenu(Scanner sc) {

        ProductDAO dao = new ProductDAO();
        int choice;

        do {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Stock Quantity: ");
                    int stock = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Supplier: ");
                    String supplier = sc.nextLine();

                    if (price <= 0 || stock < 0) {
                        System.out.println("Invalid price or stock quantity!");
                    } else {
                        dao.addProduct(id, name, category,
                                    price, stock, supplier);
                    }
                    break;

                case 2:
                    dao.displayProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    dao.searchProduct(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Product ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Product Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("New Supplier: ");
                    String newSupplier = sc.nextLine();

                    if (newPrice <= 0) {
                        System.out.println("Price must be positive!");
                    } else {
                        dao.updateProduct(updateId, newName,
                                        newCategory, newPrice,
                                        newSupplier);
                    }
                    break;

                case 5:
                    System.out.print("Enter Product ID to Delete: ");
                    dao.deleteProduct(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Database connection
        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("Cannot start application!");
            sc.close();
            return;
        }

        // Test Product
        Product p1 = new Product(
            101, "Laptop", "Electronics",
            55000, 10, "Dell"
        );

        p1.displayProduct();

        // Test User inheritance
        User admin = new Admin(1, "Hari");
        admin.displayRole();

        // Test Shopping Cart
        ShoppingCart cart = new ShoppingCart();

        cart.addItem(new CartItem(p1, 2));

        cart.displayCart();

        // Test Payment polymorphism
        System.out.println("\nSelect Payment Mode:");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Card");

        int choice = sc.nextInt();

        Payment payment = null;

        switch (choice) {

            case 1:
                payment = new CashPayment();
                break;

            case 2:
                payment = new UpiPayment();
                break;

            case 3:
                payment = new CardPayment();
                break;

            default:
                System.out.println("Invalid Payment Mode!");
        }

        if (payment != null) {
            payment.processPayment(cart.calculateTotal());
        }

        try {
            con.close();
            System.out.println("Database Disconnected!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\n========== CHECKOUT ==========");

        CheckoutDAO checkoutDAO = new CheckoutDAO();

        boolean success = checkoutDAO.checkout(
            1,
            "Card",
            cart.getItems()
        );

        if (success) {
            System.out.println("Order saved successfully!");
        } else {
            System.out.println("Order could not be saved!");
        }

        

        salesReportMenu(sc);

        inventoryMenu(sc);

        customerMenu(sc);

        sc.close();
    }
}
