package cationary;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import admintools.AdminController;
import admintools.AdminPanel;
import service.AuthenticationService;
import service.BreedService;
import service.QuizService;
import service.ServiceFactory;

/**
 * Handles database connections and panel population for the Cat Dictionary application.
 * Uses ServiceFactory to create service instances, reducing coupling.
 */
public class DBInitializer {
    private DatabaseManager dbManager;
    private ServiceFactory serviceFactory;
    
    /**
     * Constructor initializes the database manager and service factory
     */
    public DBInitializer() {
        try {
            this.dbManager = new DatabaseManager();
            this.serviceFactory = new ServiceFactory(dbManager);
        } catch (Exception e) {
            System.err.println("Failed to initialize database manager: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Gets the database manager instance
     */
    public DatabaseManager getDatabaseManager() {
        return dbManager;
    }
    
    /**
     * Gets an authentication service instance
     */
    public AuthenticationService getAuthenticationService() {
        return serviceFactory.createAuthenticationService();
    }
    
    /**
     * Populates the Cationary panel with database content.
     */
    public void populateCationaryPanel(JPanel panel, ActionListener homeAction) {
        try {
            // Create the service using factory
            BreedService breedService = serviceFactory.createBreedService();
            
            // Create the controller with the service
            CationaryController controller = new CationaryController(breedService);
            
            // Create CationaryPanel with controller
            CationaryPanel catPanel = new CationaryPanel(homeAction, controller);
            
            // Add to panel
            panel.removeAll();
            panel.setLayout(new BorderLayout());
            panel.add(catPanel, BorderLayout.CENTER);
            panel.revalidate();
            panel.repaint();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, 
                "Error loading cat dictionary: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Populates the Quiz panel with database content.
     */
    public void populateQuizPanel(JPanel panel, ActionListener homeAction) {
        try {
            // Create service using factory
            QuizService quizService = serviceFactory.createQuizService();
            
            // Create and add Quiz panel
            QuizPanel quizPanel = new QuizPanel(homeAction, quizService);
            
            panel.removeAll();
            panel.setLayout(new BorderLayout());
            panel.add(quizPanel, BorderLayout.CENTER);
            panel.revalidate();
            panel.repaint();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, 
                "Error loading quiz: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Populates the Admin panel with necessary components.
     */
    public void populateAdminPanel(JPanel panel, ActionListener homeAction) {
        try {
            // Create admin controller with database manager
            AdminController controller = new AdminController(dbManager);
            
            // Create and add Admin panel
            AdminPanel adminPanel = new AdminPanel(homeAction, controller);
            
            panel.removeAll();
            panel.setLayout(new BorderLayout());
            panel.add(adminPanel, BorderLayout.CENTER);
            panel.revalidate();
            panel.repaint();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(panel, 
                "Error loading admin panel: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Closes the database connection.
     */
    public void closeConnection() {
        if (dbManager != null) {
            dbManager.closeConnection();
        }
    }
}