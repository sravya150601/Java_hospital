package models;

/**
 * User class represents a system user (Admin or Receptionist)
 * This class stores user credentials and role information
 */
public class User {
    private String username;
    private String password;
    private String role; // "Admin" or "Receptionist"
    
    /**
     * Constructor to create a new User
     * @param username The username for login
     * @param password The password for authentication
     * @param role The user's role (Admin or Receptionist)
     */
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    // Getters and Setters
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
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    /**
     * Validates user credentials
     * @param inputPassword The password to validate
     * @return true if password matches, false otherwise
     */
    public boolean validatePassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    @Override
    public String toString() {
        return username + "," + password + "," + role;
    }
}

