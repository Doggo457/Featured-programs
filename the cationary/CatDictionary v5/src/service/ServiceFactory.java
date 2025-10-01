package service;

import cationary.DatabaseManager;
import dao.*;

/**
 * Factory for creating service instances.
 * This decouples service creation from the rest of the application.
 */
public class ServiceFactory {
    private final DatabaseManager dbManager;
    
    /**
     * Creates a new ServiceFactory.
     * 
     * @param dbManager The database manager
     */
    public ServiceFactory(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }
    
    /**
     * Creates a BreedService instance.
     * 
     * @return A configured BreedService
     */
    public BreedService createBreedService() {
        BreedDAO breedDAO = new BreedDAO(dbManager);
        CareInfoDAO careInfoDAO = new CareInfoDAO(dbManager);
        TendencyDAO tendencyDAO = new TendencyDAO(dbManager);
        HealthIssueDAO healthIssueDAO = new HealthIssueDAO(dbManager);
        
        return new BreedServiceImpl(breedDAO, careInfoDAO, tendencyDAO, healthIssueDAO);
    }
    
    /**
     * Creates a QuizService instance.
     * 
     * @return A configured QuizService
     */
    public QuizService createQuizService() {
        QuizDAO quizDAO = new QuizDAO(dbManager);
        QuestionDAO questionDAO = new QuestionDAO(dbManager);
        AnswerDAO answerDAO = new AnswerDAO(dbManager);
        
        return new QuizServiceImpl(quizDAO, questionDAO, answerDAO);
    }
    
    /**
     * Creates an AuthenticationService instance.
     * 
     * @return A configured AuthenticationService
     */
    public AuthenticationService createAuthenticationService() {
        return new AuthenticationService(dbManager);
    }
}