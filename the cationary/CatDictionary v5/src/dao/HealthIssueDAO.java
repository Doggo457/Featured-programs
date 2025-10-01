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
 * Data Access Object for health issue operations.
 */
public class HealthIssueDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public HealthIssueDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Gets all health issues from the database.
     */
    public List<Object[]> getAllHealthIssues() throws SQLException {
        List<Object[]> issues = new ArrayList<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT issue_id, issue_name, description, symptoms FROM health_issue")) {
            
            while (rs.next()) {
                Object[] issue = new Object[4];
                issue[0] = rs.getInt("issue_id");
                issue[1] = rs.getString("issue_name");
                issue[2] = rs.getString("description");
                issue[3] = rs.getString("symptoms");
                issues.add(issue);
            }
        }
        
        return issues;
    }
    
    /**
     * Gets health issues for a specific breed.
     */
    public List<Object[]> getHealthIssuesForBreed(int breedId) throws SQLException {
        List<Object[]> issues = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT h.issue_id, h.issue_name, h.description, h.symptoms, bh.prevalence " +
                 "FROM health_issue h " +
                 "JOIN breed_health_issue bh ON h.issue_id = bh.issue_id " +
                 "WHERE bh.breed_id = ?")) {
            
            pstmt.setInt(1, breedId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] issue = new Object[5];
                    issue[0] = rs.getInt("issue_id");
                    issue[1] = rs.getString("issue_name");
                    issue[2] = rs.getString("description");
                    issue[3] = rs.getString("symptoms");
                    issue[4] = rs.getFloat("prevalence");
                    issues.add(issue);
                }
            }
        }
        
        return issues;
    }
    
    /**
     * Associates health issues with a breed.
     */
    public void addBreedHealthIssue(int breedId, int issueId, float prevalence) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO breed_health_issue (breed_id, issue_id, prevalence) VALUES (?, ?, ?)")) {
            
            pstmt.setInt(1, breedId);
            pstmt.setInt(2, issueId);
            pstmt.setFloat(3, prevalence);
            
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Gets a map of health issue names to IDs.
     */
    public Map<String, Integer> getHealthIssueNameToIdMap() throws SQLException {
        Map<String, Integer> issueMap = new HashMap<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT issue_id, issue_name FROM health_issue")) {
            
            while (rs.next()) {
                issueMap.put(rs.getString("issue_name"), rs.getInt("issue_id"));
            }
        }
        
        return issueMap;
    }
}