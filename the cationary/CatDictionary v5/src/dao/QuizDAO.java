package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.table.DefaultTableModel;

import cationary.DatabaseManager;

import java.sql.Timestamp;

/**
 * Data Access Object for quiz information.
 */
public class QuizDAO {
    private DatabaseManager dbManager;
    
    public QuizDAO(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Gets all quizzes from the database.
     */
    public List<Object[]> getAllQuizzes() throws SQLException {
        List<Object[]> quizzes = new ArrayList<>();
        
        String query = "SELECT * FROM quiz";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Object[] quiz = {
                    rs.getInt("quiz_id"),
                    rs.getString("quiz_name"),
                    rs.getString("description"),
                    rs.getString("difficulty_level")
                };
                quizzes.add(quiz);
            }
        }
        
        return quizzes;
    }
    
    /**
     * Gets a quiz by its ID.
     */
    public Object[] getQuizById(int quizId) throws SQLException {
        String query = "SELECT * FROM quiz WHERE quiz_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Object[] {
                        rs.getInt("quiz_id"),
                        rs.getString("quiz_name"),
                        rs.getString("description"),
                        rs.getString("difficulty_level")
                    };
                }
            }
        }
        
        return null;
    }
    
    /**
     * Populates a table model with quiz data.
     */
    public void populateQuizTableModel(DefaultTableModel model) throws SQLException {
        // Clear existing rows
        model.setRowCount(0);
        
        // Add columns if not already added
        if (model.getColumnCount() == 0) {
            model.addColumn("ID");
            model.addColumn("Quiz Name");
            model.addColumn("Description");
            model.addColumn("Difficulty Level");
        }
        
        // Add data rows
        for (Object[] quiz : getAllQuizzes()) {
            model.addRow(quiz);
        }
    }
    
    /**
     * Adds a new quiz to the database.
     */
    public int addQuiz(String quizName, String description, String difficultyLevel) throws SQLException {
        String query = "INSERT INTO quiz (quiz_name, description, difficulty_level) VALUES (?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, quizName);
            stmt.setString(2, description);
            stmt.setString(3, difficultyLevel);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating quiz failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating quiz failed, no ID obtained.");
                }
            }
        }
    }
    
    /**
     * Updates an existing quiz in the database.
     */
    public void updateQuiz(int quizId, String quizName, String description, String difficultyLevel) throws SQLException {
        String query = "UPDATE quiz SET quiz_name = ?, description = ?, difficulty_level = ? WHERE quiz_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, quizName);
            stmt.setString(2, description);
            stmt.setString(3, difficultyLevel);
            stmt.setInt(4, quizId);
            
            stmt.executeUpdate();
        }
    }
    
    /**
     * Deletes a quiz from the database.
     */
    public void deleteQuiz(int quizId) throws SQLException {
        String query = "DELETE FROM quiz WHERE quiz_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            stmt.executeUpdate();
        }
    }
    
    /**
     * Get the DatabaseManager instance.
     */
    public DatabaseManager getDatabaseManager() {
        return dbManager;
    }
    
    /**
     * Add a quiz result to the database.
     */
    public int addQuizResult(int quizId, float score, Date dateCompleted) throws SQLException {
        String query = "INSERT INTO quiz_result (quiz_id, score, date_completed) VALUES (?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, quizId);
            stmt.setFloat(2, score);
            stmt.setTimestamp(3, new Timestamp(dateCompleted.getTime()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating quiz result failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating quiz result failed, no ID obtained.");
                }
            }
        }
    }
    
    /**
     * Gets all quiz results from the database.
     */
    public List<Object[]> getQuizResults() throws SQLException {
        List<Object[]> results = new ArrayList<>();
        
        String query = "SELECT * FROM quiz_result ORDER BY date_completed DESC";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Object[] result = {
                    rs.getInt("result_id"),
                    rs.getInt("quiz_id"),
                    rs.getFloat("score"),
                    rs.getTimestamp("date_completed")
                };
                results.add(result);
            }
        }
        
        return results;
    }
    
    /**
     * Gets quiz results for a specific quiz.
     */
    public List<Object[]> getQuizResultsForQuiz(int quizId) throws SQLException {
        List<Object[]> results = new ArrayList<>();
        
        String query = "SELECT * FROM quiz_result WHERE quiz_id = ? ORDER BY date_completed DESC";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Object[] result = {
                        rs.getInt("result_id"),
                        rs.getInt("quiz_id"),
                        rs.getFloat("score"),
                        rs.getTimestamp("date_completed")
                    };
                    results.add(result);
                }
            }
        }
        
        return results;
    }
    
    /**
     * Gets the average score for a specific quiz.
     */
    public float getAverageScoreForQuiz(int quizId) throws SQLException {
        String query = "SELECT AVG(score) AS avg_score FROM quiz_result WHERE quiz_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getFloat("avg_score");
                }
            }
        }
        
        return -1; // Return -1 if no results exist
    }
    
    /**
     * Deletes a quiz result from the database.
     */
    public void deleteQuizResult(int resultId) throws SQLException {
        String query = "DELETE FROM quiz_result WHERE result_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, resultId);
            stmt.executeUpdate();
        }
    }
    
    /**
     * Populates a table model with quiz results data.
     */
    public void populateQuizResultsTableModel(DefaultTableModel model) throws SQLException {
        // Clear existing rows
        model.setRowCount(0);
        
        // Add columns if not already added
        if (model.getColumnCount() == 0) {
            model.addColumn("Result ID");
            model.addColumn("Quiz ID");
            model.addColumn("Quiz Name");
            model.addColumn("Score");
            model.addColumn("Date Completed");
        }
        
        // Get all quiz results
        List<Object[]> results = getQuizResults();
        
        // Add data rows with quiz names
        for (Object[] result : results) {
            int quizId = (Integer) result[1];
            Object[] quiz = getQuizById(quizId);
            String quizName = quiz != null ? (String) quiz[1] : "Unknown";
            
            model.addRow(new Object[] {
                result[0], // result_id
                result[1], // quiz_id
                quizName,  // quiz_name
                result[2], // score
                result[3]  // date_completed
            });
        }
    }
}