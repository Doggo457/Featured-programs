package cationary;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Handles database connection management for the cat dictionary application.
 */
public class DatabaseManager {
    // Database connection parameters
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/cat_database";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Replace with actual password if needed
    
    private Connection connection;
    
    /**
     * Gets a connection to the database.
     */
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Create a connection to the database
                // Modern JDBC doesn't require explicit driver loading
                connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
            } catch (SQLException e) {
                throw new SQLException("Failed to connect to database: " + e.getMessage(), e);
            }
        }
        return connection;
    }
    
    /**
     * Closes the database connection if it's open.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
            e.printStackTrace();
        }
    }
}