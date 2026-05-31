import core.StudentManager;
import core.userservice;
import gui.GUI;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main application launcher and single-point-of-entry for the Student
 * Management System.
 * Connects the business logic core classes (StudentManager, userservice) with
 * the visual presentation layer (GUI).
 * Written with basic, clean structure perfect for a first-year college project
 * presentation.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Attempt to set the native Operating System Look & Feel (so the application
        // matches Windows styled borders/inputs)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // If native Look & Feel fails, Swing fallback keeps the application safe
        }

        // 2. Initialize the core business data managers (these handle active students
        // and admin logins in-memory)
        StudentManager studentManager = new StudentManager();
        userservice userService = new userservice();

        // 3. Start and display the visual JFrame in a thread-safe manner (standard
        // Swing practice)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Initialize the JFrame GUI by passing our initialized data managers as
                // parameters
                GUI frame = new GUI(studentManager, userService);

                // Make the GUI window visible on screen
                frame.setVisible(true);
            }
        });
    }
}
