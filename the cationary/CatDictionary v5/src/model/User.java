package model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * User entity class for authentication and authorization.
 */
public class User {
    private int userId;
    private String username;
    private String password; // Store hashed password in production
    private String email;
    private String firstName;
    private String lastName;
    private LocalDateTime creationDate;
    private LocalDateTime lastLogin;
    private Set<String> roles;
    
    /**
     * Default constructor
     */
    public User() {
        this.roles = new HashSet<>();
    }
    
    /**
     * Constructor with basic fields
     */
    public User(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.roles = new HashSet<>();
        this.creationDate = LocalDateTime.now();
    }
    
    /**
     * Full constructor
     */
    public User(int userId, String username, String password, String email, 
                String firstName, String lastName, LocalDateTime creationDate, 
                LocalDateTime lastLogin) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.creationDate = creationDate;
        this.lastLogin = lastLogin;
        this.roles = new HashSet<>();
    }
    
    // Getters and Setters
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public LocalDateTime getCreationDate() {
        return creationDate;
    }
    
    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }
    
    public LocalDateTime getLastLogin() {
        return lastLogin;
    }
    
    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }
    
    public Set<String> getRoles() {
        return roles;
    }
    
    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
    
    /**
     * Add a role to this user
     */
    public void addRole(String role) {
        this.roles.add(role);
    }
    
    /**
     * Check if user has a specific role
     */
    public boolean hasRole(String role) {
        return this.roles.contains(role);
    }
    
    /**
     * Check if user is an admin
     */
    public boolean isAdmin() {
        return hasRole("ADMIN");
    }
    
    /**
     * Get the user's full name
     */
    public String getFullName() {
        if (firstName != null && lastName != null) {
            return firstName + " " + lastName;
        } else if (firstName != null) {
            return firstName;
        } else if (lastName != null) {
            return lastName;
        } else {
            return username;
        }
    }
}