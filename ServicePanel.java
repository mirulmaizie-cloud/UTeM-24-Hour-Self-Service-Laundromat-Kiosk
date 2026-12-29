import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Abstract base class for all self-service selection panels.
 * Demonstrates Abstraction, Inheritance, and Mouse Event handling.
 */
public abstract class ServicePanel extends JPanel {
    private Border defaultBorder;
    private Border hoverBorder;

    public ServicePanel(String title) {
        defaultBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(180, 195, 210), 1), title);
        hoverBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(25, 95, 180), 2), title);

        setBorder(defaultBorder);
        setBackground(Color.WHITE);

        // Mouse Event: Highlight panel on hover
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(245, 250, 255));
                setBorder(hoverBorder);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(Color.WHITE);
                setBorder(defaultBorder);
            }
        });
    }

    public abstract double calculateCost();
    public abstract String getSelectionSummary();
    public abstract void resetPanel();
}