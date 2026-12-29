import javax.swing.*;

/**
 * Entry point for the UTeM 24-Hour Self-Service Laundromat Kiosk application.
 */
public class LaundromatApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Default Swing LookAndFeel applied: " + e.getMessage());
            }
            new LaundromatKioskGUI();
        });
    }
}