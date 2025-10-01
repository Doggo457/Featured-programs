package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cationary.DatabaseManager;

/**
 * Data Access Object for cat breed operations.
 */
public class BreedDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public BreedDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Gets all cat breeds from the database.
     */
    public List<Object[]> getAllBreeds() throws SQLException {
        List<Object[]> breeds = new ArrayList<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT breed_id, breed_name, origin, life_expectancy FROM cat_breed")) {
            
            while (rs.next()) {
                Object[] breed = new Object[4];
                breed[0] = rs.getInt("breed_id");
                breed[1] = rs.getString("breed_name");
                breed[2] = rs.getString("origin");
                breed[3] = rs.getString("life_expectancy");
                breeds.add(breed);
            }
        }
        
        return breeds;
    }
    
    /**
     * Gets a specific breed by ID.
     */
    public Object[] getBreedById(int breedId) throws SQLException {
        Object[] breed = null;
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT breed_id, breed_name, origin, life_expectancy FROM cat_breed WHERE breed_id = ?")) {
            
            pstmt.setInt(1, breedId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    breed = new Object[4];
                    breed[0] = rs.getInt("breed_id");
                    breed[1] = rs.getString("breed_name");
                    breed[2] = rs.getString("origin");
                    breed[3] = rs.getString("life_expectancy");
                }
            }
        }
        
        return breed;
    }
    
    /**
     * Adds a new cat breed to the database.
     */
    public int addBreed(BreedInfo breed) throws SQLException {
        int generatedId = -1;
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO cat_breed (breed_name, origin, life_expectancy) VALUES (?, ?, ?)",
                 Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, breed.getName());
            pstmt.setString(2, breed.getOrigin());
            pstmt.setString(3, breed.getLifeExpectancy());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating cat breed failed, no rows affected.");
            }
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                } else {
                    throw new SQLException("Creating cat breed failed, no ID obtained.");
                }
            }
        }
        
        return generatedId;
    }
    
    /**
     * BreedInfo class to hold breed data.
     */
    public static class BreedInfo {
        private int id;
        private String name;
        private String origin;
        private String lifeExpectancy;
        
        // Getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getOrigin() { return origin; }
        public void setOrigin(String origin) { this.origin = origin; }
        
        public String getLifeExpectancy() { return lifeExpectancy; }
        public void setLifeExpectancy(String lifeExpectancy) { this.lifeExpectancy = lifeExpectancy; }
    }
}