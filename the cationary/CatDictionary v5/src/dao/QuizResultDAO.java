package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import cationary.DatabaseManager;

/**
 * Data Access Object for quiz result operations.
 */
public class QuizResultDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public QuizResultDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Gets all quiz results for a specific user.
     */
    public List<Object[]> getQuizResultsForUser(int userId) throws SQLException {
        List<Object[]> results = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT qr.result_id, q.quiz_name, qr.score, qr.date_completed " +
                 "FROM quiz_result qr " +
                 "JOIN quiz q ON qr.quiz_id = q.quiz_id " +
                 "WHERE qr.user_id = ? " +
                 "ORDER BY qr.date_completed DESC")) {
            
            pstmt.setInt(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] result = new Object[4];
                    result[0] = rs.getInt("result_id");
                    result[1] = rs.getString("quiz_name");
                    result[2] = rs.getFloat("score");
                    
                    Timestamp dateCompleted = rs.getTimestamp("date_completed");
                    result[3] = dateCompleted != null ? dateCompleted.toLocalDateTime() : null;
                    
                    results.add(result);
                }
            }
        }
        
        return results;
    }
    
    /**
     * Saves a quiz result for a user.
     */
    public int saveQuizResult(int quizId, int userId, float score) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO quiz_result (quiz_id, user_id, score, date_completed) " +
                 "VALUES (?, ?, ?, ?)",
                 PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, quizId);
            pstmt.setInt(2, userId);
            pstmt.setFloat(3, score);
            pstmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Saving quiz result failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Saving quiz result failed, no ID obtained.");
                }
            }
        }
    }
    
    /**
     * Gets overall statistics for a user's quiz performance.
     */
    public Object[] getUserQuizStats(int userId) throws SQLException {
        Object[] stats = new Object[4];
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT COUNT(*) as quiz_count, " +
                 "AVG(score) as avg_score, " +
                 "MAX(score) as best_score, " +
                 "MIN(score) as worst_score " +
                 "FROM quiz_result " +
                 "WHERE user_id = ?")) {
            
            pstmt.setInt(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    stats[0] = rs.getInt("quiz_count");
                    stats[1] = rs.getFloat("avg_score");
                    stats[2] = rs.getFloat("best_score");
                    stats[3] = rs.getFloat("worst_score");
                } else {
                    stats[0] = 0; // No quizzes taken
                    stats[1] = 0.0f;
                    stats[2] = 0.0f;
                    stats[3] = 0.0f;
                }
            }
        }
        
        return stats;
    }
    
    /**
     * Gets recent quiz results for all users (for admin dashboard).
     */
    public List<Object[]> getRecentQuizResults(int limit) throws SQLException {
        List<Object[]> results = new ArrayList<>();
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT qr.result_id, q.quiz_name, u.username, qr.score, qr.date_completed " +
                 "FROM quiz_result qr " +
                 "JOIN quiz q ON qr.quiz_id = q.quiz_id " +
                 "JOIN user u ON qr.user_id = u.user_id " +
                 "ORDER BY qr.date_completed DESC " +
                 "LIMIT ?")) {
            
            pstmt.setInt(1, limit);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Object[] result = new Object[5];
                    result[0] = rs.getInt("result_id");
                    result[1] = rs.getString("quiz_name");
                    result[2] = rs.getString("username");
                    result[3] = rs.getFloat("score");
                    
                    Timestamp dateCompleted = rs.getTimestamp("date_completed");
                    result[4] = dateCompleted != null ? dateCompleted.toLocalDateTime() : null;
                    
                    results.add(result);
                }
            }
        }
        
        return results;
    }
}