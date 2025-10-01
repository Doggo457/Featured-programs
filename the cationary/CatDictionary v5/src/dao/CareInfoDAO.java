package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import cationary.DatabaseManager;

/**
 * Data Access Object for cat care information operations.
 */
public class CareInfoDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public CareInfoDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Gets care information for a specific breed.
     */
    public List<Object[]> getCareInfoForBreed(int breedId) throws SQLException {
        List<Object[]> careInfoList = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT care_id, grooming_needs, diet_recommendations FROM care_information WHERE breed_id = ?")) {
            
            pstmt.setInt(1, breedId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] careInfo = new Object[4]; // Including breed_id
                    careInfo[0] = rs.getInt("care_id");
                    careInfo[1] = breedId;
                    careInfo[2] = rs.getString("grooming_needs");
                    careInfo[3] = rs.getString("diet_recommendations");
                    careInfoList.add(careInfo);
                }
            }
        }
        
        return careInfoList;
    }
    
    /**
     * Adds care information for a breed.
     */
    public void addCareInfo(CareInfo careInfo) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO care_information (breed_id, grooming_needs, diet_recommendations) VALUES (?, ?, ?)")) {
            
            pstmt.setInt(1, careInfo.getBreedId());
            pstmt.setString(2, careInfo.getGroomingNeeds());
            pstmt.setString(3, careInfo.getDietRecommendations());
            
            pstmt.executeUpdate();
        }
    }
    
    /**
     * CareInfo class to hold care information data.
     */
    public static class CareInfo {
        private int id;
        private int breedId;
        private String groomingNeeds;
        private String dietRecommendations;
        
        // Getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        
        public int getBreedId() { return breedId; }
        public void setBreedId(int breedId) { this.breedId = breedId; }
        
        public String getGroomingNeeds() { return groomingNeeds; }
        public void setGroomingNeeds(String groomingNeeds) { this.groomingNeeds = groomingNeeds; }
        
        public String getDietRecommendations() { return dietRecommendations; }
        public void setDietRecommendations(String dietRecommendations) { this.dietRecommendations = dietRecommendations; }
    }
}