package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// This class gives the rest of the program a database connection.
public class DatabaseConnection {

    // Connection settings. CHANGE PASS to your own MySQL password.
    private static final String URL = "jdbc:mysql://localhost:3306/classroom_db";
    private static final String USER = "root";
    private static final String PASS = "root"; // <-- change this to your MySQL password

    // Returns a live connection to the MySQL database.
    public static Connection getConnection() throws SQLException {
        try {
            // Load the MySQL JDBC driver (the connector JAR you add in IntelliJ).
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // If the JAR is missing, give a clear message.
            throw new SQLException("MySQL JDBC Driver not found. Add the connector JAR.", e);
        }
        // DriverManager opens the actual connection using our settings.
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
