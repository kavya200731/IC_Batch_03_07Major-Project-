
package util;

import java.sql.*;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/retail_store";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "Hari@9515";

    public static Connection getConnection() {

        Connection con = null;

        try {
            con = DriverManager.getConnection(
                URL, USERNAME, PASSWORD
            );

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}
