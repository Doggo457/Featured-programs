package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import cationary.DatabaseManager;
import model.User;

/**
 * Data Access Object for User operations.
 */
public class UserDAO extends BaseDAO {
    
    /**
     * Constructor with database manager.
     */
    public UserDAO(DatabaseManager dbManager) {
        super(dbManager);
    }
    
    /**
     * Finds a user by username.
     */
    public User findByUsername(String username) throws SQLException {
        User user = null;
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT u.*, r.role_name FROM user u " +
                 "LEFT JOIN user_role ur ON u.user_id = ur.user_id " +
                 "LEFT JOIN role r ON ur.role_id = r.role_id " +
                 "WHERE u.username = ?")) {
            
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    if (user == null) {
                        user = extractUserFromResultSet(rs);
                    }
                    
                    // Add role if present
                    String roleName = rs.getString("role_name");
                    if (roleName != null) {
                        user.addRole(roleName);
                    }
                }
            }
        }
        
        return user;
    }
    
    /**
     * Finds a user by email address.
     */
    public User findByEmail(String email) throws SQLException {
        User user = null;
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT u.*, r.role_name FROM user u " +
                 "LEFT JOIN user_role ur ON u.user_id = ur.user_id " +
                 "LEFT JOIN role r ON ur.role_id = r.role_id " +
                 "WHERE u.email = ?")) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    if (user == null) {
                        user = extractUserFromResultSet(rs);
                    }
                    
                    // Add role if present
                    String roleName = rs.getString("role_name");
                    if (roleName != null) {
                        user.addRole(roleName);
                    }
                }
            }
        }
        
        return user;
    }
    
    /**
     * Finds a user by ID.
     */
    public User findById(int userId) throws SQLException {
        User user = null;
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "SELECT u.*, r.role_name FROM user u " +
                 "LEFT JOIN user_role ur ON u.user_id = ur.user_id " +
                 "LEFT JOIN role r ON ur.role_id = r.role_id " +
                 "WHERE u.user_id = ?")) {
            
            pstmt.setInt(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    if (user == null) {
                        user = extractUserFromResultSet(rs);
                    }
                    
                    // Add role if present
                    String roleName = rs.getString("role_name");
                    if (roleName != null) {
                        user.addRole(roleName);
                    }
                }
            }
        }
        
        return user;
    }
    
    /**
     * Creates a new user in the database.
     */
    public User createUser(User user) throws SQLException {
        Connection conn = null;
        
        try {
            conn = getConnection();
            conn.setAutoCommit(false);
            
            // Insert user
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "INSERT INTO user (username, password, email, first_name, last_name, creation_date) " +
                    "VALUES (?, ?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getPassword());
                pstmt.setString(3, user.getEmail());
                pstmt.setString(4, user.getFirstName());
                pstmt.setString(5, user.getLastName());
                pstmt.setTimestamp(6, user.getCreationDate() != null ? 
                        Timestamp.valueOf(user.getCreationDate()) : 
                        Timestamp.valueOf(LocalDateTime.now()));
                
                int affectedRows = pstmt.executeUpdate();
                
                if (affectedRows == 0) {
                    throw new SQLException("Creating user failed, no rows affected.");
                }
                
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        user.setUserId(generatedKeys.getInt(1));
                    } else {
                        throw new SQLException("Creating user failed, no ID obtained.");
                    }
                }
            }
            
            // By default, add USER role to new users
            if (!user.hasRole("ADMIN")) {
                user.addRole("USER");
            }
            
            // Add roles
            for (String role : user.getRoles()) {
                int roleId = getRoleIdByName(conn, role);
                
                try (PreparedStatement pstmt = conn.prepareStatement(
                        "INSERT INTO user_role (user_id, role_id) VALUES (?, ?)")) {
                    
                    pstmt.setInt(1, user.getUserId());
                    pstmt.setInt(2, roleId);
                    pstmt.executeUpdate();
                }
            }
            
            conn.commit();
            return user;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    /**
     * Updates a user's information.
     */
    public boolean updateUser(User user) throws SQLException {
        Connection conn = null;
        
        try {
            conn = getConnection();
            conn.setAutoCommit(false);
            
            // Update user
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "UPDATE user SET username = ?, password = ?, email = ?, " +
                    "first_name = ?, last_name = ?, last_login = ? " +
                    "WHERE user_id = ?")) {
                
                pstmt.setString(1, user.getUsername());
                pstmt.setString(2, user.getPassword());
                pstmt.setString(3, user.getEmail());
                pstmt.setString(4, user.getFirstName());
                pstmt.setString(5, user.getLastName());
                pstmt.setTimestamp(6, user.getLastLogin() != null ? 
                        Timestamp.valueOf(user.getLastLogin()) : null);
                pstmt.setInt(7, user.getUserId());
                
                pstmt.executeUpdate();
            }
            
            // Update roles (delete and recreate)
            try (PreparedStatement pstmt = conn.prepareStatement(
                    "DELETE FROM user_role WHERE user_id = ?")) {
                
                pstmt.setInt(1, user.getUserId());
                pstmt.executeUpdate();
            }
            
            for (String role : user.getRoles()) {
                int roleId = getRoleIdByName(conn, role);
                
                try (PreparedStatement pstmt = conn.prepareStatement(
                        "INSERT INTO user_role (user_id, role_id) VALUES (?, ?)")) {
                    
                    pstmt.setInt(1, user.getUserId());
                    pstmt.setInt(2, roleId);
                    pstmt.executeUpdate();
                }
            }
            
            conn.commit();
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    /**
     * Updates a user's last login time to now.
     */
    public void updateLastLogin(int userId) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "UPDATE user SET last_login = ? WHERE user_id = ?")) {
            
            pstmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setInt(2, userId);
            
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Gets a list of all users.
     */
    public List<User> getAllUsers() throws SQLException {
        List<User> users = new ArrayList<>();
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT u.user_id, u.username, u.email, u.first_name, u.last_name, " +
                 "u.creation_date, u.last_login " +
                 "FROM user u ORDER BY u.username")) {
            
            while (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                
                Timestamp creationDate = rs.getTimestamp("creation_date");
                if (creationDate != null) {
                    user.setCreationDate(creationDate.toLocalDateTime());
                }
                
                Timestamp lastLogin = rs.getTimestamp("last_login");
                if (lastLogin != null) {
                    user.setLastLogin(lastLogin.toLocalDateTime());
                }
                
                // Load roles
                loadUserRoles(conn, user);
                
                users.add(user);
            }
        }
        
        return users;
    }
    
    /**
     * Helper method to load roles for a user.
     */
    private void loadUserRoles(Connection conn, User user) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(
                "SELECT r.role_name FROM role r " +
                "JOIN user_role ur ON r.role_id = ur.role_id " +
                "WHERE ur.user_id = ?")) {
            
            pstmt.setInt(1, user.getUserId());
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    user.addRole(rs.getString("role_name"));
                }
            }
        }
    }
    
    /**
     * Helper method to get role ID by name.
     */
    private int getRoleIdByName(Connection conn, String roleName) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(
                "SELECT role_id FROM role WHERE role_name = ?")) {
            
            pstmt.setString(1, roleName);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("role_id");
                } else {
                    throw new SQLException("Role not found: " + roleName);
                }
            }
        }
    }
    
    /**
     * Helper method to extract user from result set.
     */
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setEmail(rs.getString("email"));
        user.setFirstName(rs.getString("first_name"));
        user.setLastName(rs.getString("last_name"));
        
        Timestamp creationDate = rs.getTimestamp("creation_date");
        if (creationDate != null) {
            user.setCreationDate(creationDate.toLocalDateTime());
        }
        
        Timestamp lastLogin = rs.getTimestamp("last_login");
        if (lastLogin != null) {
            user.setLastLogin(lastLogin.toLocalDateTime());
        }
        
        return user;
    }
}