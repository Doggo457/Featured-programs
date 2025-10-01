package service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import dao.AnswerDAO;
import dao.QuestionDAO;
import dao.QuizDAO;

/**
 * Implementation of the QuizService interface.
 */
public class QuizServiceImpl implements QuizService {
    private final QuizDAO quizDAO;
    private final QuestionDAO questionDAO;
    private final AnswerDAO answerDAO;
    
    /**
     * Creates a new QuizServiceImpl with the specified DAOs.
     * 
     * @param quizDAO Data access for quizzes
     * @param questionDAO Data access for questions
     * @param answerDAO Data access for answers
     */
    public QuizServiceImpl(QuizDAO quizDAO, QuestionDAO questionDAO, AnswerDAO answerDAO) {
        this.quizDAO = quizDAO;
        this.questionDAO = questionDAO;
        this.answerDAO = answerDAO;
    }
    
    @Override
    public List<Object[]> getAllQuizzes() throws SQLException {
        return quizDAO.getAllQuizzes();
    }
    
    @Override
    public List<Object[]> getQuestionsForQuiz(int quizId) throws SQLException {
        return questionDAO.getQuestionsForQuiz(quizId);
    }
    
    @Override
    public List<Object[]> getAnswersForQuestion(int questionId) throws SQLException {
        return answerDAO.getAnswersForQuestion(questionId);
    }
    
    @Override
    public void addQuizResult(int quizId, float score, Date completionDate) throws SQLException {
        quizDAO.addQuizResult(quizId, score, completionDate);
    }
}