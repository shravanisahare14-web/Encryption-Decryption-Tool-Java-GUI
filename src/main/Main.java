package main;

import gui.EncryptionFrame;
import javax.swing.*;

/**
 * Main - Entry point for the Encryption Decryption Tool.
 * Initializes the GUI application with proper error handling.
 */
public class Main {

    public static void main(String[] args) {
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for native feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

                // Create and show the main window
                EncryptionFrame frame = new EncryptionFrame();
                frame.setVisible(true);

            } catch (Exception e) {
                System.err.println("Failed to start application: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(
                    null,
                    "Failed to start application: " + e.getMessage() + "\n\nPlease ensure Java 8 or higher is installed.",
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
