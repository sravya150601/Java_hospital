package gui;

import models.User;
import utils.DataManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * LoginScreen provides the authentication interface for the clinic management system
 * Validates user credentials and navigates to appropriate dashboard based on user role
 */
public class LoginScreen extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private List<User> users;
    
    /**
     * Constructor initializes the login screen UI
     */
    public LoginScreen() {
        // Load users from data file
        users = DataManager.loadUsers();
        
        // Set up the frame
        setTitle("Clinic Management Login");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Initialize UI components
        initializeComponents();
    }
    
    /**
     * Initializes and arranges all UI components
     */
    private void initializeComponents() {
        // Main panel with padding
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Clinic Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username label and field
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(usernameField, gbc);
        
        // Password label and field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        formPanel.add(passwordField, gbc);
        
        // Login button
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setPreferredSize(new Dimension(200, 40));
        loginButton.setBackground(new Color(220, 230, 240));
        loginButton.addActionListener(e -> handleLogin());
        formPanel.add(loginButton, gbc);
        
        // Add Enter key listener to password field
        passwordField.addActionListener(e -> handleLogin());
        
        // Info panel for default credentials
        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(new Color(255, 255, 220));
        infoPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        JLabel infoLabel = new JLabel("<html><center><b>Default Credentials:</b><br>" +
                                      "Admin: admin / admin123<br>" +
                                      "Receptionist: receptionist / recep123</center></html>");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        infoPanel.add(infoLabel);
        
        // Add panels to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Handles login button click event
     * Validates credentials and opens appropriate dashboard
     */
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        // Input validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter both username and password.",
                "Login Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Authenticate user
        User authenticatedUser = authenticateUser(username, password);
        
        if (authenticatedUser != null) {
            // Successful login
            this.dispose(); // Close login window
            
            // Open appropriate dashboard based on role
            if (authenticatedUser.getRole().equals("Admin")) {
                new AdminDashboard().setVisible(true);
            } else if (authenticatedUser.getRole().equals("Receptionist")) {
                new ReceptionistDashboard().setVisible(true);
            }
        } else {
            // Failed login
            JOptionPane.showMessageDialog(this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE);
            passwordField.setText(""); // Clear password field
        }
    }
    
    /**
     * Authenticates user credentials against stored users
     * @param username The username to authenticate
     * @param password The password to validate
     * @return User object if authentication successful, null otherwise
     */
    private User authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.validatePassword(password)) {
                return user;
            }
        }
        return null;
    }
}

