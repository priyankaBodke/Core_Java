package Mysql;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySqlDemo {
    public static void main(String[] args) {
        try {
            // Step 1: Register the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Get Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Jdbc?useSSL=false", "root", "system123");

            // Step 3: Create Statement object
            Statement stmt = con.createStatement();

            // Step 4: Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM emp");

            // Step 5: Process the result
            while (rs.next()) {
                System.out.println(rs.getInt("eno") + "  " + rs.getString("ename"));
            }

            // Step 6: Close resources
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
