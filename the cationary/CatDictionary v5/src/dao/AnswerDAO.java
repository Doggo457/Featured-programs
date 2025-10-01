package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import cationary.DatabaseManager;

/**
 * Data Access Object for answer-related database operations
 */
public class AnswerDAO {
    private DatabaseManager dbManager;
    
    /**
     * Constructor for AnswerDAO
     */
    public AnswerDAO(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Get all answers for a specific question
     */
    public List<Object[]> getAnswersForQuestion(int questionId) throws SQLException {
        System.out.println("Querying for answers with question ID: " + questionId);
        List<Object[]> answers = new ArrayList<>();
        String query = "SELECT answer_id, answer_text, is_correct FROM answer WHERE question_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, questionId);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                int count = 0;
                while (resultSet.next()) {
                    count++;
                    Object[] answer = new Object[3];
                    answer[0] = resultSet.getInt("answer_id");
                    answer[1] = resultSet.getString("answer_text");
                    answer[2] = resultSet.getBoolean("is_correct");
                    answers.add(answer);
                    System.out.println("Found answer: " + answer[1]);
                }
                System.out.println("Total answers found: " + count);
            }
        }
        
        return answers;
    }
    
    /**
     * Add a new answer to the database
     */
    public void addAnswer(int questionId, String answerText, boolean isCorrect) throws SQLException {
        String query = "INSERT INTO answer (question_id, answer_text, is_correct) VALUES (?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, questionId);
            statement.setString(2, answerText);
            statement.setBoolean(3, isCorrect);
            statement.executeUpdate();
        }
    }
    
    /**
     * Update an existing answer
     */
    public void updateAnswer(int answerId, String answerText, boolean isCorrect) throws SQLException {
        String query = "UPDATE answer SET answer_text = ?, is_correct = ? WHERE answer_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setString(1, answerText);
            statement.setBoolean(2, isCorrect);
            statement.setInt(3, answerId);
            statement.executeUpdate();
        }
    }
    
    public List<Integer> getAllQuestionIds() throws SQLException {
        List<Integer> ids = new ArrayList<>();
        String query = "SELECT question_id FROM question";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("question_id"));
            }
        }
        
        return ids;
    }
    
    public boolean testConnection() {
        try (Connection conn = dbManager.getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    /**
     * Delete an answer from the database
     */
    public void deleteAnswer(int answerId) throws SQLException {
        String query = "DELETE FROM answer WHERE answer_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, answerId);
            statement.executeUpdate();
        }
    }
}