package service;

import java.sql.SQLException;
import java.time.LocalDateTime;

import cationary.DatabaseManager;
import dao.UserDAO;
import model.User;

/**
 * Service for user authentication and registration
 */
public class AuthenticationService {
    private UserDAO userDAO;
    private User currentUser;
    
    /**
     * Constructor with database manager
     */
    public AuthenticationService(DatabaseManager dbManager) {
        this.userDAO = new UserDAO(dbManager);
    }
    
    /**
     * Attempts to log in a user
     */
    public boolean login(String username, String password) throws SQLException {
        // Try to find user by username first
        User user = userDAO.findByUsername(username);
        
        // If not found, try by email
        if (user == null) {
            user = userDAO.findByEmail(username);
        }
        
        // Verify password
        if (user != null && verifyPassword(user, password)) {
            // Update last login time
            userDAO.updateLastLogin(user.getUserId());
            
            // Set current user
            this.currentUser = user;
            return true;
        }
        
        return false;
    }
    
    /**
     * Registers a new user
     */
    public User register(String username, String password, String email, 
                         String firstName, String lastName) throws SQLException {
        // Check if username or email already exists
        if (userDAO.findByUsername(username) != null) {
            throw new SQLException("Username already exists");
        }
        
        if (userDAO.findByEmail(email) != null) {
            throw new SQLException("Email already exists");
        }
        
        // Create and save new user
        User user = new User(username, password, email);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setCreationDate(LocalDateTime.now());
        
        // By default, add USER role
        user.addRole("USER");
        
        return userDAO.createUser(user);
    }
    
    /**
     * Logs out the current user
     */
    public void logout() {
        this.currentUser = null;
    }
    
    /**
     * Gets the currently logged-in user
     */
    public User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Checks if a user is currently logged in
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    /**
     * Verifies password against user's stored password
     */
    private boolean verifyPassword(User user, String password) {
        // In a real application, use a secure password hashing algorithm
        return user.getPassword().equals(password);
    }
}