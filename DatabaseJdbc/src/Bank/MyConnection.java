package Bank;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            String url = "jdbc:mysql://localhost:3306/Bank?useSSL=false"; // Replace with your DB name
            String user = "root"; // Replace with your DB username
            String password = "system123"; // Replace with your DB password

            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e);
        }
        return con;
    }
}
