package connectionProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 * Provides a MySQL database connection
 * @author Sovon Roy
 */
public class CP {
    private static Connection con;

    public static Connection getConnection() {
        try {
            // Load the MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // First connect without specific database to create it if needed
            String initialUrl = "jdbc:mysql://localhost:3306/";
            String user = "root";
            String password = "root";
            
            Connection initialCon = DriverManager.getConnection(initialUrl, user, password);
            
            // Create database if it doesn't exist
            Statement stmt = initialCon.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS Studentmanagement");
            stmt.close();
            initialCon.close();

            // Now connect to the specific database
            String url = "jdbc:mysql://localhost:3306/Studentmanagement";
            con = DriverManager.getConnection(url, user, password);
            
            System.out.println("✅ Database connection established successfully!");
            
        } catch (Exception e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }

        return con;
    }
}