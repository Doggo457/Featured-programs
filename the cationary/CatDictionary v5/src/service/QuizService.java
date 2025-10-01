package service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

/**
 * Service interface for quiz-related operations.
 */
public interface QuizService {
    /**
     * Gets all quizzes from the database.
     * 
     * @return List of quiz data objects
     * @throws SQLException if there is an error accessing the database
     */
    List<Object[]> getAllQuizzes() throws SQLException;
    
    /**
     * Gets all questions for a specific quiz.
     * 
     * @param quizId The ID of the quiz
     * @return List of question objects
     * @throws SQLException if there is an error accessing the database
     */
    List<Object[]> getQuestionsForQuiz(int quizId) throws SQLException;
    
    /**
     * Gets all answers for a specific question.
     * 
     * @param questionId The ID of the question
     * @return List of answer objects
     * @throws SQLException if there is an error accessing the database
     */
    List<Object[]> getAnswersForQuestion(int questionId) throws SQLException;
    
    /**
     * Adds a quiz result to the database.
     * 
     * @param quizId The ID of the quiz
     * @param score The score achieved
     * @param completionDate The date of completion
     * @throws SQLException if there is an error accessing the database
     */
    void addQuizResult(int quizId, float score, Date completionDate) throws SQLException;
}