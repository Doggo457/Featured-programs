package cationary;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import dao.QuizResultDAO;
import model.User;
import service.AuthenticationService;

/**
 * Panel for displaying user profile and quiz scores.
 */
public class UserProfilePanel extends JPanel {
    
    private static final long serialVersionUID = 1L;
    
    private AuthenticationService authService;
    private QuizResultDAO quizResultDAO;
    private JPanel contentPanel;
    
    // Date formatter
    private static final DateTimeFormatter DATE_FORMAT = 
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    /**
     * Creates a new UserProfilePanel.
     */
    public UserProfilePanel(ActionListener homeAction, AuthenticationService authService,
                           QuizResultDAO quizResultDAO) {
        this.authService = authService;
        this.quizResultDAO = quizResultDAO;
        
        setLayout(new BorderLayout());
        setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create header
        JPanel headerPanel = createHeaderPanel("User Profile");
        add(headerPanel, BorderLayout.NORTH);
        
        // Create center content panel
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        contentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(contentPanel, BorderLayout.CENTER);
        
        // Create back button panel
        JPanel backButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backButtonPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        backButtonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JButton homeButton = new JButton("Back to Home");
        UIStyleManager.styleButton(homeButton);
        homeButton.addActionListener(homeAction);
        backButtonPanel.add(homeButton);
        
        // Add logout button
        JButton logoutButton = new JButton("Logout");
        UIStyleManager.styleButton(logoutButton);
        logoutButton.addActionListener(e -> handleLogout(homeAction));
        backButtonPanel.add(Box.createHorizontalStrut(10));
        backButtonPanel.add(logoutButton);
        
        add(backButtonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Creates a header panel with title.
     */
    private JPanel createHeaderPanel(String title) {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(UIStyleManager.WHITE);
        titleLabel.setFont(UIStyleManager.HEADER_FONT);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    /**
     * Refreshes the panel content with current user data.
     */
    public void refreshPanel() {
        contentPanel.removeAll();
        
        User currentUser = authService.getCurrentUser();
        
        if (currentUser != null) {
            // Main content panel
            JPanel userContentPanel = new JPanel(new BorderLayout(20, 20));
            userContentPanel.setBackground(UIStyleManager.WHITE);
            userContentPanel.setBorder(UIStyleManager.createPanelBorder());
            
            // Add user profile section
            userContentPanel.add(createProfileSection(currentUser), BorderLayout.NORTH);
            
            try {
                // Add quiz stats section
                Object[] stats = quizResultDAO.getUserQuizStats(currentUser.getUserId());
                userContentPanel.add(createStatsSection(stats), BorderLayout.CENTER);
                
                // Add quiz results table
                List<Object[]> results = quizResultDAO.getQuizResultsForUser(currentUser.getUserId());
                userContentPanel.add(createQuizResultsSection(results), BorderLayout.SOUTH);
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, 
                    "Error loading quiz results: " + e.getMessage(), 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
            
            contentPanel.add(userContentPanel, BorderLayout.CENTER);
        } else {
            // Not logged in message
            JPanel messagePanel = new JPanel(new BorderLayout());
            messagePanel.setBackground(UIStyleManager.WHITE);
            messagePanel.setBorder(UIStyleManager.createPanelBorder());
            
            JLabel messageLabel = new JLabel("Please log in to view your profile.");
            messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            messageLabel.setFont(UIStyleManager.SUBHEADER_FONT);
            messageLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
            messageLabel.setBorder(new EmptyBorder(50, 20, 50, 20));
            
            messagePanel.add(messageLabel, BorderLayout.CENTER);
            contentPanel.add(messagePanel, BorderLayout.CENTER);
        }
        
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Creates the user profile section.
     */
    private JPanel createProfileSection(User user) {
        JPanel profilePanel = new JPanel(new GridBagLayout());
        profilePanel.setBackground(UIStyleManager.WHITE);
        profilePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIStyleManager.PRIMARY_COLOR),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 15);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Welcome header
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        JLabel welcomeLabel = new JLabel("Welcome, " + user.getFullName() + "!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        profilePanel.add(welcomeLabel, gbc);
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        profilePanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        profilePanel.add(new JLabel(user.getUsername()), gbc);
        
        // Email
        gbc.gridx = 2;
        profilePanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 3;
        profilePanel.add(new JLabel(user.getEmail()), gbc);
        
        // Account created
        gbc.gridx = 0;
        gbc.gridy = 2;
        profilePanel.add(new JLabel("Account Created:"), gbc);
        
        gbc.gridx = 1;
        LocalDateTime creationDate = user.getCreationDate();
        profilePanel.add(new JLabel(creationDate != null ? creationDate.format(DATE_FORMAT) : "N/A"), gbc);
        
        // Last login
        gbc.gridx = 2;
        profilePanel.add(new JLabel("Last Login:"), gbc);
        
        gbc.gridx = 3;
        LocalDateTime lastLogin = user.getLastLogin();
        profilePanel.add(new JLabel(lastLogin != null ? lastLogin.format(DATE_FORMAT) : "N/A"), gbc);
        
        // User role
        gbc.gridx = 0;
        gbc.gridy = 3;
        profilePanel.add(new JLabel("Role:"), gbc);
        
        gbc.gridx = 1;
        String roleText = user.isAdmin() ? "Administrator" : "Regular User";
        JLabel roleLabel = new JLabel(roleText);
        roleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        roleLabel.setForeground(user.isAdmin() ? 
                new java.awt.Color(128, 0, 0) : UIStyleManager.PRIMARY_COLOR);
        profilePanel.add(roleLabel, gbc);
        
        return profilePanel;
    }
    
    /**
     * Creates the quiz statistics section.
     */
    private JPanel createStatsSection(Object[] stats) {
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBackground(UIStyleManager.WHITE);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIStyleManager.PRIMARY_COLOR),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 15);
        
        // Section title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel titleLabel = new JLabel("Quiz Statistics");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        statsPanel.add(titleLabel, gbc);
        
        // Quizzes taken
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        statsPanel.add(new JLabel("Quizzes Taken:"), gbc);
        
        gbc.gridx = 1;
        statsPanel.add(new JLabel(String.valueOf(stats[0])), gbc);
        
        // Average score
        gbc.gridx = 2;
        statsPanel.add(new JLabel("Average Score:"), gbc);
        
        gbc.gridx = 3;
        float avgScore = (Float)stats[1];
        statsPanel.add(new JLabel(String.format("%.1f%%", avgScore)), gbc);
        
        // Best score
        gbc.gridx = 0;
        gbc.gridy = 2;
        statsPanel.add(new JLabel("Best Score:"), gbc);
        
        gbc.gridx = 1;
        float bestScore = (Float)stats[2];
        JLabel bestScoreLabel = new JLabel(String.format("%.1f%%", bestScore));
        bestScoreLabel.setForeground(new java.awt.Color(0, 128, 0));
        statsPanel.add(bestScoreLabel, gbc);
        
        // Worst score
        gbc.gridx = 2;
        statsPanel.add(new JLabel("Worst Score:"), gbc);
        
        gbc.gridx = 3;
        float worstScore = (Float)stats[3];
        JLabel worstScoreLabel = new JLabel(String.format("%.1f%%", worstScore));
        worstScoreLabel.setForeground(new java.awt.Color(128, 0, 0));
        statsPanel.add(worstScoreLabel, gbc);
        
        return statsPanel;
    }
    
    /**
     * Creates the quiz results section with a table.
     */
    private JPanel createQuizResultsSection(List<Object[]> results) {
        JPanel resultsPanel = new JPanel(new BorderLayout(0, 10));
        resultsPanel.setBackground(UIStyleManager.WHITE);
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Section title
        JLabel titleLabel = new JLabel("Quiz Results");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        resultsPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Create table model
        String[] columnNames = {"Quiz Name", "Score", "Date Completed"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells non-editable
            }
        };
        
        // Add data to table model
        for (Object[] result : results) {
            String quizName = (String) result[1];
            Float score = (Float) result[2];
            LocalDateTime dateCompleted = (LocalDateTime) result[3];
            
            Object[] rowData = {
                quizName,
                String.format("%.1f%%", score),
                dateCompleted != null ? dateCompleted.format(DATE_FORMAT) : "N/A"
            };
            
            tableModel.addRow(rowData);
        }
        
        // Create table
        JTable resultsTable = new JTable(tableModel);
        resultsTable.getTableHeader().setReorderingAllowed(false);
        resultsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        resultsTable.setRowHeight(25);
        resultsTable.setFillsViewportHeight(true);
        
        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(resultsTable);
        scrollPane.setPreferredSize(new Dimension(0, 200));
        resultsPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Add message if no results
        if (results.isEmpty()) {
            JLabel noResultsLabel = new JLabel("No quiz results found. Take a quiz to see your scores here!");
            noResultsLabel.setHorizontalAlignment(SwingConstants.CENTER);
            noResultsLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
            noResultsLabel.setBorder(new EmptyBorder(20, 0, 0, 0));
            resultsPanel.add(noResultsLabel, BorderLayout.CENTER);
        }
        
        return resultsPanel;
    }
    
    /**
     * Handles logout button action.
     */
    private void handleLogout(ActionListener homeAction) {
        int response = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to log out?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (response == JOptionPane.YES_OPTION) {
            authService.logout();
            JOptionPane.showMessageDialog(this,
                "You have been logged out.",
                "Logout Successful",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Return to home screen
            homeAction.actionPerformed(null);
        }
    }
}