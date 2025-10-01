package admintools;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cationary.DatabaseManager;
import dao.BreedDAO;
import dao.BreedDAO.BreedInfo;
import dao.CareInfoDAO;
import dao.HealthIssueDAO;
import dao.TendencyDAO;

/**
 * Controller for admin operations to manage cat breed data in the database.
 */
public class AdminController {
    private DatabaseManager dbManager;
    private BreedDAO breedDAO;
    private CareInfoDAO careInfoDAO;
    private HealthIssueDAO healthIssueDAO;
    private TendencyDAO tendencyDAO;
    private Map<String, Integer> healthIssueMap;
    private Map<String, Integer> tendencyMap;
    
    /**
     * Constructor initializes the database manager and DAOs.
     */
    public AdminController(DatabaseManager dbManager) {
        this.dbManager = dbManager;
        this.breedDAO = new BreedDAO(dbManager);
        this.careInfoDAO = new CareInfoDAO(dbManager);
        this.healthIssueDAO = new HealthIssueDAO(dbManager);
        this.tendencyDAO = new TendencyDAO(dbManager);
        this.healthIssueMap = new HashMap<>();
        this.tendencyMap = new HashMap<>();
    }
    
    /**
     * Gets all health issues from the database.
     */
    public List<String> getAllHealthIssues() throws SQLException {
        List<String> issues = new ArrayList<>();
        
        // Get health issues from DAO
        List<Object[]> healthIssues = healthIssueDAO.getAllHealthIssues();
        
        // Convert to name list and build map
        for (Object[] issue : healthIssues) {
            int id = (Integer) issue[0];
            String name = (String) issue[1];
            issues.add(name);
            healthIssueMap.put(name, id);
        }
        
        return issues;
    }
    
    /**
     * Gets all cat tendencies from the database.
     */
    public List<String> getAllTendencies() throws SQLException {
        List<String> tendencies = new ArrayList<>();
        
        // Get tendencies from DAO
        List<Object[]> tendencyList = tendencyDAO.getAllTendencies();
        
        // Convert to name list and build map
        for (Object[] tendency : tendencyList) {
            int id = (Integer) tendency[0];
            String name = (String) tendency[1];
            tendencies.add(name);
            tendencyMap.put(name, id);
        }
        
        return tendencies;
    }
    
    /**
     * Adds a new cat breed to the database with all related information.
     */
    public boolean addNewBreed(String name, String origin, String lifeExpectancy,
            String grooming, String diet, List<String> healthIssues,
            List<String> tendencies, int intensity, float prevalence) throws SQLException {
        
        Connection conn = null;
        
        try {
            // Get a new connection for this transaction
            conn = dbManager.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Create and populate breed info
            BreedInfo breedInfo = new BreedInfo();
            breedInfo.setName(name);
            breedInfo.setOrigin(origin);
            breedInfo.setLifeExpectancy(lifeExpectancy);
            
            // Add breed - use the current connection rather than creating a new one
            int breedId = addBreed(conn, breedInfo);
            
            if (breedId == -1) {
                throw new SQLException("Creating cat breed failed, no ID obtained.");
            }
            
            // Add care info - use the current connection
            addCareInfo(conn, breedId, grooming, diet);
            
            // Add health issues - use the current connection
            if (!healthIssues.isEmpty()) {
                for (String issue : healthIssues) {
                    int issueId = healthIssueMap.get(issue);
                    addBreedHealthIssue(conn, breedId, issueId, prevalence);
                }
            }
            
            // Add tendencies - use the current connection
            if (!tendencies.isEmpty()) {
                for (String tendency : tendencies) {
                    int tendencyId = tendencyMap.get(tendency);
                    addBreedTendency(conn, breedId, tendencyId, intensity);
                }
            }
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    System.err.println("Transaction is being rolled back");
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    /**
     * Adds a breed to the database using the provided connection.
     */
    private int addBreed(Connection conn, BreedInfo breedInfo) throws SQLException {
        java.sql.PreparedStatement pstmt = null;
        java.sql.ResultSet rs = null;
        
        try {
            pstmt = conn.prepareStatement(
                "INSERT INTO cat_breed (breed_name, origin, life_expectancy) VALUES (?, ?, ?)",
                java.sql.Statement.RETURN_GENERATED_KEYS
            );
            
            pstmt.setString(1, breedInfo.getName());
            pstmt.setString(2, breedInfo.getOrigin());
            pstmt.setString(3, breedInfo.getLifeExpectancy());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating cat breed failed, no rows affected.");
            }
            
            rs = pstmt.getGeneratedKeys();
            
            if (rs.next()) {
                return rs.getInt(1);
            } else {
                throw new SQLException("Creating cat breed failed, no ID obtained.");
            }
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pstmt != null) {
                pstmt.close();
            }
        }
    }
    
    /**
     * Adds care information for a breed using the provided connection.
     */
    private void addCareInfo(Connection conn, int breedId, String grooming, String diet) throws SQLException {
        java.sql.PreparedStatement pstmt = null;
        
        try {
            pstmt = conn.prepareStatement(
                "INSERT INTO care_information (breed_id, grooming_needs, diet_recommendations) VALUES (?, ?, ?)"
            );
            
            pstmt.setInt(1, breedId);
            pstmt.setString(2, grooming);
            pstmt.setString(3, diet);
            
            pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }
    }
    
    /**
     * Adds a health issue to a breed using the provided connection.
     */
    private void addBreedHealthIssue(Connection conn, int breedId, int issueId, float prevalence) throws SQLException {
        java.sql.PreparedStatement pstmt = null;
        
        try {
            pstmt = conn.prepareStatement(
                "INSERT INTO breed_health_issue (breed_id, issue_id, prevalence) VALUES (?, ?, ?)"
            );
            
            pstmt.setInt(1, breedId);
            pstmt.setInt(2, issueId);
            pstmt.setFloat(3, prevalence);
            
            pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }
    }
    
    /**
     * Adds a tendency to a breed using the provided connection.
     */
    private void addBreedTendency(Connection conn, int breedId, int tendencyId, int intensity) throws SQLException {
        java.sql.PreparedStatement pstmt = null;
        
        try {
            pstmt = conn.prepareStatement(
                "INSERT INTO breed_tendency (breed_id, tendency_id, intensity) VALUES (?, ?, ?)"
            );
            
            pstmt.setInt(1, breedId);
            pstmt.setInt(2, tendencyId);
            pstmt.setInt(3, intensity);
            
            pstmt.executeUpdate();
        } finally {
            if (pstmt != null) {
                pstmt.close();
            }
        }
    }
    
    /**
     * Shows an error message dialog.
     */
    public void showErrorMessage(java.awt.Component component, String message, String title) {
        javax.swing.JOptionPane.showMessageDialog(
            component, message, title, javax.swing.JOptionPane.ERROR_MESSAGE);
    }
}