package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cationary.DatabaseManager;

/**
 * Data Access Object for cat tendency operations.
 */
public class TendencyDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public TendencyDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Gets all cat tendencies from the database.
     */
    public List<Object[]> getAllTendencies() throws SQLException {
        List<Object[]> tendencies = new ArrayList<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT tendency_id, tendency_name, description FROM cat_tendency")) {
            
            while (rs.next()) {
                Object[] tendency = new Object[3];
                tendency[0] = rs.getInt("tendency_id");
                tendency[1] = rs.getString("tendency_name");
                tendency[2] = rs.getString("description");
                tendencies.add(tendency);
            }
        }
        
        return tendencies;
    }
    
    /**
     * Gets tendencies for a specific breed.
     */
    public List<Object[]> getTendenciesForBreed(int breedId) throws SQLException {
        List<Object[]> tendencies = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT t.tendency_id, t.tendency_name, t.description, bt.intensity " +
                 "FROM cat_tendency t " +
                 "JOIN breed_tendency bt ON t.tendency_id = bt.tendency_id " +
                 "WHERE bt.breed_id = ?")) {
            
            pstmt.setInt(1, breedId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] tendency = new Object[4];
                    tendency[0] = rs.getInt("tendency_id");
                    tendency[1] = rs.getString("tendency_name");
                    tendency[2] = rs.getString("description");
                    tendency[3] = rs.getInt("intensity");
                    tendencies.add(tendency);
                }
            }
        }
        
        return tendencies;
    }
    
    /**
     * Associates tendencies with a breed.
     */
    public void addBreedTendency(int breedId, int tendencyId, int intensity) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO breed_tendency (breed_id, tendency_id, intensity) VALUES (?, ?, ?)")) {
            
            pstmt.setInt(1, breedId);
            pstmt.setInt(2, tendencyId);
            pstmt.setInt(3, intensity);
            
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Gets a map of tendency names to IDs.
     */
    public Map<String, Integer> getTendencyNameToIdMap() throws SQLException {
        Map<String, Integer> tendencyMap = new HashMap<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT tendency_id, tendency_name FROM cat_tendency")) {
            
            while (rs.next()) {
                tendencyMap.put(rs.getString("tendency_name"), rs.getInt("tendency_id"));
            }
        }
        
        return tendencyMap;
    }
}