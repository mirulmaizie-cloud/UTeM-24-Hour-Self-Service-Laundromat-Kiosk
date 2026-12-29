import javax.swing.*;
import java.awt.*;

/**
 * Displays the top kiosk welcome banner with icon.
 */
public class BannerPanel extends JPanel {
    public BannerPanel() {
        setLayout(new BorderLayout(10, 5));
        setBackground(new Color(25, 65, 115));
        setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel iconLabel = new JLabel(IconHelper.createIcon("WASHER", Color.WHITE, 36));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);

        JLabel titleLabel = new JLabel("UTeM 24-HOUR SELF-SERVICE LAUNDROMAT", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Touchscreen Self-Service Kiosk | Open 24/7 | No Staff Required", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(210, 230, 255));

        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        add(iconLabel, BorderLayout.WEST);
        add(textPanel, BorderLayout.CENTER);
    }
}