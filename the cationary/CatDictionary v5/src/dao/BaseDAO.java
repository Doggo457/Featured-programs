package dao;

import java.sql.Connection;
import java.sql.SQLException;

import cationary.DatabaseManager;

/**
 * Base interface for Data Access Objects.
 */
public abstract class BaseDAO {
    protected DatabaseManager dbManager;
    
    /**
     * Constructor with database manager.
     */
    public BaseDAO(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Gets a database connection.
     */
    protected Connection getConnection() throws SQLException {
        return dbManager.getConnection();
    }
}