package cationary;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import model.User;
import service.AuthenticationService;

/**
 * Panel for user login and registration.
 */
public class LoginPanel extends JPanel {
    
    private static final long serialVersionUID = 1L;
    
    // Main panels
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private static final String LOGIN_CARD = "LOGIN";
    private static final String REGISTER_CARD = "REGISTER";
    
    // Login form components
    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;
    
    // Registration form components
    private JTextField regUsernameField;
    private JPasswordField regPasswordField;
    private JPasswordField regConfirmPasswordField;
    private JTextField regEmailField;
    private JTextField regFirstNameField;
    private JTextField regLastNameField;
    
    // Services
    private AuthenticationService authService;
    
    // Callback when login state changes
    private Runnable onLoginStateChanged;
    
    /**
     * Creates a new LoginPanel.
     */
    public LoginPanel(ActionListener homeAction, AuthenticationService authService, 
                      Runnable onLoginStateChanged) {
        this.authService = authService;
        this.onLoginStateChanged = onLoginStateChanged;
        
        setLayout(new BorderLayout());
        setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create header
        JPanel headerPanel = createHeaderPanel("User Authentication");
        add(headerPanel, BorderLayout.NORTH);
        
        // Create center panel with card layout
        cardPanel = new JPanel();
        cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);
        cardPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        add(cardPanel, BorderLayout.CENTER);
        
        // Create back button panel
        JPanel backButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        backButtonPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        backButtonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JButton homeButton = new JButton("Back to Home");
        UIStyleManager.styleButton(homeButton);
        homeButton.addActionListener(homeAction);
        backButtonPanel.add(homeButton);
        
        add(backButtonPanel, BorderLayout.SOUTH);
        
        // Create login and registration forms
        JPanel loginForm = createLoginForm();
        JPanel registerForm = createRegisterForm();
        
        cardPanel.add(loginForm, LOGIN_CARD);
        cardPanel.add(registerForm, REGISTER_CARD);
        
        // Show login form by default
        cardLayout.show(cardPanel, LOGIN_CARD);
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
     * Creates the login form.
     */
    private JPanel createLoginForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Form container with centering
        JPanel formContainer = new JPanel();
        formContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
        formContainer.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Actual form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIStyleManager.WHITE);
        formPanel.setBorder(UIStyleManager.createPanelBorder());
        formPanel.setPreferredSize(new Dimension(400, 320));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("Login to Your Account");
        titleLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(titleLabel, gbc);
        
        // Username field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Username or Email:"), gbc);
        
        gbc.gridx = 1;
        loginUsernameField = new JTextField(15);
        formPanel.add(loginUsernameField, gbc);
        
        // Password field
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        loginPasswordField = new JPasswordField(15);
        formPanel.add(loginPasswordField, gbc);
        
        // Add some space
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(Box.createVerticalStrut(20), gbc);
        
        // Login button
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(UIStyleManager.WHITE);
        
        JButton loginButton = new JButton("Login");
        UIStyleManager.styleButton(loginButton);
        loginButton.addActionListener(e -> handleLogin());
        buttonPanel.add(loginButton);
        
        formPanel.add(buttonPanel, gbc);
        
        // Link to registration
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel linkPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        linkPanel.setBackground(UIStyleManager.WHITE);
        
        JLabel registerLink = new JLabel("Don't have an account? Register");
        registerLink.setForeground(UIStyleManager.PRIMARY_COLOR);
        registerLink.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        registerLink.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cardLayout.show(cardPanel, REGISTER_CARD);
            }
        });
        linkPanel.add(registerLink);
        
        formPanel.add(linkPanel, gbc);
        
        // Add form to container
        formContainer.add(formPanel);
        panel.add(formContainer, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Creates the registration form.
     */
    private JPanel createRegisterForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Form container with centering
        JPanel formContainer = new JPanel();
        formContainer.setLayout(new FlowLayout(FlowLayout.CENTER));
        formContainer.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Actual form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIStyleManager.WHITE);
        formPanel.setBorder(UIStyleManager.createPanelBorder());
        formPanel.setPreferredSize(new Dimension(450, 450));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel titleLabel = new JLabel("Create New Account");
        titleLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(titleLabel, gbc);
        
        // Username field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        regUsernameField = new JTextField(20);
        formPanel.add(regUsernameField, gbc);
        
        // Email field
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 1;
        regEmailField = new JTextField(20);
        formPanel.add(regEmailField, gbc);
        
        // Password field
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        regPasswordField = new JPasswordField(20);
        formPanel.add(regPasswordField, gbc);
        
        // Confirm Password field
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Confirm Password:"), gbc);
        
        gbc.gridx = 1;
        regConfirmPasswordField = new JPasswordField(20);
        formPanel.add(regConfirmPasswordField, gbc);
        
        // First Name field
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("First Name:"), gbc);
        
        gbc.gridx = 1;
        regFirstNameField = new JTextField(20);
        formPanel.add(regFirstNameField, gbc);
        
        // Last Name field
        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("Last Name:"), gbc);
        
        gbc.gridx = 1;
        regLastNameField = new JTextField(20);
        formPanel.add(regLastNameField, gbc);
        
        // Add some space
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(Box.createVerticalStrut(20), gbc);
        
        // Register button
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(UIStyleManager.WHITE);
        
        JButton registerButton = new JButton("Register");
        UIStyleManager.styleButton(registerButton);
        registerButton.addActionListener(e -> handleRegistration());
        buttonPanel.add(registerButton);
        
        formPanel.add(buttonPanel, gbc);
        
        // Link to login
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        JPanel linkPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        linkPanel.setBackground(UIStyleManager.WHITE);
        
        JLabel loginLink = new JLabel("Already have an account? Login");
        loginLink.setForeground(UIStyleManager.PRIMARY_COLOR);
        loginLink.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        loginLink.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cardLayout.show(cardPanel, LOGIN_CARD);
            }
        });
        linkPanel.add(loginLink);
        
        formPanel.add(linkPanel, gbc);
        
        // Add form to container
        formContainer.add(formPanel);
        panel.add(formContainer, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Handles login button action.
     */
    private void handleLogin() {
        String username = loginUsernameField.getText().trim();
        String password = new String(loginPasswordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both username and password.", 
                "Login Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            boolean success = authService.login(username, password);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Login successful. Welcome, " + authService.getCurrentUser().getFullName() + "!", 
                    "Login Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear fields
                loginUsernameField.setText("");
                loginPasswordField.setText("");
                
                // Notify parent of login state change
                if (onLoginStateChanged != null) {
                    onLoginStateChanged.run();
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Invalid username or password. Please try again.", 
                    "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Database error: " + e.getMessage(), 
                "Login Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Handles registration button action.
     */
    private void handleRegistration() {
        String username = regUsernameField.getText().trim();
        String email = regEmailField.getText().trim();
        String password = new String(regPasswordField.getPassword());
        String confirmPassword = new String(regConfirmPasswordField.getPassword());
        String firstName = regFirstNameField.getText().trim();
        String lastName = regLastNameField.getText().trim();
        
        // Basic validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Username, email, and password are required.", 
                "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, 
                "Passwords do not match.", 
                "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate email format (simple check)
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid email address.", 
                "Registration Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            User user = authService.register(username, password, email, firstName, lastName);
            
            if (user != null) {
                JOptionPane.showMessageDialog(this, 
                    "Registration successful. You can now log in.", 
                    "Registration Success", JOptionPane.INFORMATION_MESSAGE);
                
                // Clear fields
                regUsernameField.setText("");
                regEmailField.setText("");
                regPasswordField.setText("");
                regConfirmPasswordField.setText("");
                regFirstNameField.setText("");
                regLastNameField.setText("");
                
                // Switch to login card
                cardLayout.show(cardPanel, LOGIN_CARD);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Registration error: " + e.getMessage(), 
                "Registration Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Returns to the login panel from any other panel.
     */
    public void showLoginPanel() {
        cardLayout.show(cardPanel, LOGIN_CARD);
    }
    
    /**
     * Clears all form fields.
     */
    public void clearFields() {
        loginUsernameField.setText("");
        loginPasswordField.setText("");
        regUsernameField.setText("");
        regEmailField.setText("");
        regPasswordField.setText("");
        regConfirmPasswordField.setText("");
        regFirstNameField.setText("");
        regLastNameField.setText("");
    }
}