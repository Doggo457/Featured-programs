package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.DefaultTableModel;

import cationary.DatabaseManager;

/**
 * Data Access Object for quiz questions.
 */
public class QuestionDAO {
    private DatabaseManager dbManager;
    
    public QuestionDAO(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Gets all questions from the database.
     * @return List of question data as Object arrays
     * @throws SQLException If database access fails
     */
    public List<Object[]> getAllQuestions() throws SQLException {
        List<Object[]> questions = new ArrayList<>();
        
        String query = 
            "SELECT q.question_id, q.question_text, q.question_type, qz.quiz_name " +
            "FROM question q " +
            "JOIN quiz qz ON q.quiz_id = qz.quiz_id";
            
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Object[] question = {
                    rs.getInt("question_id"),
                    rs.getString("question_text"),
                    rs.getString("question_type"),
                    rs.getString("quiz_name")
                };
                questions.add(question);
            }
        }
        
        return questions;
    }
    
    /**
     * Gets questions for a specific quiz.
     * @param quizId The ID of the quiz
     * @return List of question data for the quiz
     * @throws SQLException If database access fails
     */
    public List<Object[]> getQuestionsForQuiz(int quizId) throws SQLException {
        List<Object[]> questions = new ArrayList<>();
        
        String query = "SELECT * FROM question WHERE quiz_id = ? ORDER BY RAND()";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Object[] question = {
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("question_type")
                    };
                    questions.add(question);
                }
            }
        }
        
        return questions;
    }
    
    /**
     * Gets complete questions with answers for a specific quiz.
     * @param quizId The ID of the quiz
     * @return Map of questions and their answers
     * @throws SQLException If database access fails
     */
    public Map<Map<String, Object>, List<Map<String, Object>>> getCompleteQuestionsForQuiz(int quizId) throws SQLException {
        Map<Map<String, Object>, List<Map<String, Object>>> questionAnswerMap = new LinkedHashMap<>();
        
        // First get all questions
        String questionQuery = "SELECT * FROM question WHERE quiz_id = ? ORDER BY RAND()";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(questionQuery)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int questionId = rs.getInt("question_id");
                    String questionText = rs.getString("question_text");
                    String questionType = rs.getString("question_type");
                    
                    // Create question map
                    Map<String, Object> question = new HashMap<>();
                    question.put("id", questionId);
                    question.put("text", questionText);
                    question.put("type", questionType);
                    
                    // Get answers for this question
                    List<Map<String, Object>> answers = getAnswersForQuestion(questionId);
                    
                    // Add question and its answers to the map
                    questionAnswerMap.put(question, answers);
                }
            }
        }
        
        return questionAnswerMap;
    }
    
    /**
     * Gets all answers for a specific question.
     * @param questionId The ID of the question
     * @return List of answer data for the question
     * @throws SQLException If database access fails
     */
    private List<Map<String, Object>> getAnswersForQuestion(int questionId) throws SQLException {
        List<Map<String, Object>> answers = new ArrayList<>();
        
        String query = "SELECT answer_id, answer_text, is_correct FROM answer WHERE question_id = ? ORDER BY RAND()";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, questionId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Map<String, Object> answer = new HashMap<>();
                    answer.put("id", rs.getInt("answer_id"));
                    answer.put("text", rs.getString("answer_text"));
                    answer.put("correct", rs.getBoolean("is_correct"));
                    answers.add(answer);
                }
            }
        }
        
        return answers;
    }
    
    /**
     * Gets a question by its ID.
     * @param questionId The ID of the question to find
     * @return Array of question data or null if not found
     * @throws SQLException If database access fails
     */
    public Object[] getQuestionById(int questionId) throws SQLException {
        String query = "SELECT * FROM question WHERE question_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, questionId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Object[] {
                        rs.getInt("question_id"),
                        rs.getInt("quiz_id"),
                        rs.getString("question_text"),
                        rs.getString("question_type")
                    };
                }
            }
        }
        
        return null;
    }
    
    /**
     * Gets detailed information about a question including all its answers.
     * @param questionId The ID of the question to find
     * @return Map containing question data and list of answers, or null if not found
     * @throws SQLException If database access fails
     */
    public Map<String, Object> getDetailedQuestionById(int questionId) throws SQLException {
        Object[] questionData = getQuestionById(questionId);
        
        if (questionData == null) {
            return null;
        }
        
        Map<String, Object> questionDetails = new HashMap<>();
        questionDetails.put("id", questionData[0]);
        questionDetails.put("quizId", questionData[1]);
        questionDetails.put("text", questionData[2]);
        questionDetails.put("type", questionData[3]);
        
        // Get answers for this question
        List<Map<String, Object>> answers = getAnswersForQuestion(questionId);
        questionDetails.put("answers", answers);
        
        return questionDetails;
    }
    
    /**
     * Populates a table model with question data.
     * @param model The table model to populate
     * @throws SQLException If database access fails
     */
    public void populateQuestionTableModel(DefaultTableModel model) throws SQLException {
        // Clear existing rows
        model.setRowCount(0);
        
        // Add columns if not already added
        if (model.getColumnCount() == 0) {
            model.addColumn("ID");
            model.addColumn("Question Text");
            model.addColumn("Type");
            model.addColumn("Quiz");
        }
        
        // Add data rows
        for (Object[] question : getAllQuestions()) {
            model.addRow(question);
        }
    }
    
    /**
     * Populates a table model with questions for a specific quiz.
     * @param model The table model to populate
     * @param quizId The ID of the quiz
     * @throws SQLException If database access fails
     */
    public void populateQuestionsForQuizTableModel(DefaultTableModel model, int quizId) throws SQLException {
        // Clear existing rows
        model.setRowCount(0);
        
        // Add columns if not already added
        if (model.getColumnCount() == 0) {
            model.addColumn("ID");
            model.addColumn("Question Text");
            model.addColumn("Type");
        }
        
        // Add data rows
        for (Object[] question : getQuestionsForQuiz(quizId)) {
            model.addRow(question);
        }
    }
    
    /**
     * Adds a new question to the database.
     * @param quizId The ID of the quiz this question belongs to
     * @param questionText The text of the question
     * @param questionType The type of the question
     * @return The ID of the newly added question
     * @throws SQLException If database access fails
     */
    public int addQuestion(int quizId, String questionText, String questionType) throws SQLException {
        String query = "INSERT INTO question (quiz_id, question_text, question_type) VALUES (?, ?, ?)";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, quizId);
            stmt.setString(2, questionText);
            stmt.setString(3, questionType);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating question failed, no rows affected.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new SQLException("Creating question failed, no ID obtained.");
                }
            }
        }
    }
    
    /**
     * Updates an existing question in the database.
     * @param questionId The ID of the question to update
     * @param questionText The new text of the question
     * @param questionType The new type of the question
     * @throws SQLException If database access fails
     */
    public void updateQuestion(int questionId, String questionText, String questionType) throws SQLException {
        String query = "UPDATE question SET question_text = ?, question_type = ? WHERE question_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, questionText);
            stmt.setString(2, questionType);
            stmt.setInt(3, questionId);
            
            stmt.executeUpdate();
        }
    }
    
    /**
     * Deletes a question from the database.
     * @param questionId The ID of the question to delete
     * @throws SQLException If database access fails
     */
    public void deleteQuestion(int questionId) throws SQLException {
        // First delete all answers associated with this question
        String deleteAnswersQuery = "DELETE FROM answer WHERE question_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteAnswersQuery)) {
            
            stmt.setInt(1, questionId);
            stmt.executeUpdate();
        }
        
        // Then delete the question itself
        String deleteQuestionQuery = "DELETE FROM question WHERE question_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteQuestionQuery)) {
            
            stmt.setInt(1, questionId);
            stmt.executeUpdate();
        }
    }
    
    /**
     * Counts the number of questions for a specific quiz.
     * @param quizId The ID of the quiz
     * @return The number of questions
     * @throws SQLException If database access fails
     */
    public int getQuestionCountForQuiz(int quizId) throws SQLException {
        String query = "SELECT COUNT(*) FROM question WHERE quiz_id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setInt(1, quizId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        
        return 0;
    }
}