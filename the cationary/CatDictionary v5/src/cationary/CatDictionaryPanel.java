package cationary;

import java.awt.CardLayout;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import admintools.AdminPanel;
import dao.QuizResultDAO;
import model.User;
import service.AuthenticationService;

import java.awt.FlowLayout;

/**
 * CatDictionaryPanel - Main application class for the Cat Dictionary System
 * Provides a GUI interface with multiple panels for cat-related information
 */
public class CatDictionaryPanel extends JFrame {

    // Constants
    private static final long serialVersionUID = 1L;
    private static final String HOME = "HOME";
    private static final String CATIONARY = "CATIONARY";
    private static final String QUIZ = "QUIZ";
    private static final String LOGIN = "LOGIN";
    private static final String ADMIN = "ADMIN";
    private static final String PROFILE = "PROFILE";
    private static final String PANEL1 = "PANEL1";
    private static final String PANEL2 = "PANEL2";
    private static final String PANEL3 = "PANEL3";
    
    // UI Components
    private JPanel contentPane;
    private CardLayout cardLayout;
    private DBInitializer dbInitializer;
    
    // Panel declarations
    private JPanel homePanel;
    private JPanel cationaryPanel;
    private JPanel quizPanel;
    private JPanel loginPanel;
    private JPanel adminPanel;
    private JPanel profilePanel;
    private JPanel panel1;
    private JPanel panel2;
    private JPanel panel3;
    
    // Authentication service
    private AuthenticationService authService;
    private QuizResultDAO quizResultDAO;
    
    // Actions
    private final Action cationaryAction = new NavigationAction("Cationary", "Go to Cat Dictionary", CATIONARY);
    private final Action quizAction = new NavigationAction("Quiz", "Go to Quiz", QUIZ);
    private final Action loginAction = new NavigationAction("User Login", "Go to Login Page", LOGIN);
    private final Action profileAction = new NavigationAction("My Profile", "View your profile", PROFILE);
    
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIStyleManager.setupUIDefaults();
                CatDictionaryPanel frame = new CatDictionaryPanel();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public CatDictionaryPanel() {
        initializeFrame();
        initializeDatabase();
        initializeServices();
        createPanels();
        setupContentPane();
        setupWindowListener();
        updateUIForAuthState();
    }
    
    /**
     * Initialize the main application frame
     */
    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        setTitle("Cat Dictionary System");
        
        // Add support for fullscreen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
    
    /**
     * Initialize the database connection
     */
    private void initializeDatabase() {
        dbInitializer = new DBInitializer();
    }
    
    /**
     * Initialize services
     */
    private void initializeServices() {
        // Create authentication service
        authService = dbInitializer.getAuthenticationService();
        
        // Create quiz result DAO
        quizResultDAO = new QuizResultDAO(dbInitializer.getDatabaseManager());
    }
    
    /**
     * Set up the content pane with CardLayout
     */
    private void setupContentPane() {
        contentPane = new JPanel();
        contentPane.setBackground(UIStyleManager.SECONDARY_COLOR);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        cardLayout = new CardLayout();
        contentPane.setLayout(cardLayout);
        setContentPane(contentPane);
        
        // Add all panels to the content pane
        contentPane.add(homePanel, HOME);
        contentPane.add(cationaryPanel, CATIONARY);
        contentPane.add(quizPanel, QUIZ);
        contentPane.add(loginPanel, LOGIN);
        contentPane.add(adminPanel, ADMIN);
        contentPane.add(profilePanel, PROFILE);
        contentPane.add(panel1, PANEL1);
        contentPane.add(panel2, PANEL2);
        contentPane.add(panel3, PANEL3);
        
        // Show home panel initially
        cardLayout.show(contentPane, HOME);
    }
    
    /**
     * Create all panels for the application
     */
    private void createPanels() {
        PanelFactory panelFactory = new PanelFactory(this);
        
        // Create home panel with navigation actions
        homePanel = panelFactory.createHomePanel(cationaryAction, quizAction, loginAction, profileAction);
        
        // Create content panels
        cationaryPanel = panelFactory.createCationaryPanel(dbInitializer);
        quizPanel = panelFactory.createQuizPanel(dbInitializer);
        quizPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        
        // Create login panel with auth service
        loginPanel = new LoginPanel(e -> showPanel(HOME), authService, this::updateUIForAuthState);
        
        // Create empty admin panel that will be populated when shown
        adminPanel = new JPanel();
        
        // Create profile panel
        profilePanel = new UserProfilePanel(e -> showPanel(HOME), authService, quizResultDAO);
        
        // Create info panels
        panel1 = panelFactory.createStandardPanel("Panel 1", "Cat Facts and Information", 
            "This is Panel 1 content featuring cat facts.");
        panel2 = panelFactory.createStandardPanel("Panel 2", "More Cat Information", 
            "This is Panel 2 content featuring more cat information.");
        panel3 = panelFactory.createStandardPanel("Panel 3", "Cat Care Tips", 
            "This is Panel 3 content featuring cat care tips.");
    }
    
    /**
     * Set up window listener for cleanup on close
     */
    private void setupWindowListener() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                if (dbInitializer != null) {
                    dbInitializer.closeConnection();
                }
            }
        });
    }
    
    /**
     * Shows a specific panel
     */
    public void showPanel(String panelName) {
        // Check authentication for restricted panels
        if (panelName.equals(ADMIN) && (!authService.isLoggedIn() || !authService.getCurrentUser().isAdmin())) {
            // Redirect to login if trying to access admin panel without admin privileges
            cardLayout.show(contentPane, LOGIN);
            return;
        }
        
        if (panelName.equals(PROFILE) && !authService.isLoggedIn()) {
            // Redirect to login if trying to access profile without being logged in
            cardLayout.show(contentPane, LOGIN);
            return;
        }
        
        // If showing admin panel, populate it first
        if (panelName.equals(ADMIN)) {
            dbInitializer.populateAdminPanel(adminPanel, e -> showPanel(HOME));
        }
        
        // If showing profile panel, refresh it first
        if (panelName.equals(PROFILE)) {
            ((UserProfilePanel) profilePanel).refreshPanel();
        }
        
        // Show the requested panel
        cardLayout.show(contentPane, panelName);
    }
    
    /**
     * Updates UI elements based on authentication state
     */
    private void updateUIForAuthState() {
        PanelFactory panelFactory = new PanelFactory(this);
        
        // Re-create home panel with updated actions based on auth state
        Action adminAction = null;
        
        // Only show admin action if user is admin
        if (authService.isLoggedIn() && authService.getCurrentUser().isAdmin()) {
            adminAction = new NavigationAction("Admin", "Go to Admin Panel", ADMIN);
        }
        
        // Create updated home panel
        homePanel = panelFactory.createHomePanel(cationaryAction, quizAction, 
            authService.isLoggedIn() ? profileAction : loginAction, 
            adminAction);
        
        // Update the panel in the content pane
        contentPane.add(homePanel, HOME);
        
        // If currently showing home, refresh it
        if (cardLayout.toString().contains("visible:" + HOME)) {
            cardLayout.show(contentPane, HOME);
        }
    }
    
    /**
     * Navigation action for menu buttons
     */
    private class NavigationAction extends AbstractAction {
        private static final long serialVersionUID = 1L;
        private final String destination;
        
        public NavigationAction(String name, String description, String destination) {
            putValue(NAME, name);
            putValue(SHORT_DESCRIPTION, description);
            this.destination = destination;
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            showPanel(destination);
        }
    }
}