import gui.LoginScreen;
import utils.DataManager;

import javax.swing.*;

/**
 * ClinicManagementSystem is the main entry point for the application
 * Initializes the data management system and displays the login screen
 * 
 * @author Clinic Management Team
 * @version 1.0
 */
public class ClinicManagementSystem {
    
    /**
     * Main method - entry point of the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Set the look and feel to system default for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Initialize data files (creates data directory and default files if they don't exist)
        DataManager.initializeDataFiles();
        
        // Launch the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LoginScreen loginScreen = new LoginScreen();
            loginScreen.setVisible(true);
        });
    }
}

