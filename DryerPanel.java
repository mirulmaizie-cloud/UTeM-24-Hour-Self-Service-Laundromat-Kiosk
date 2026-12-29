import javax.swing.*;
import java.awt.*;

/**
 * Panel for selecting self-service dryer duration.
 */
public class DryerPanel extends ServicePanel {
    private final double NO_DRYER = 0.00;
    private final double DRY_24_MIN = 4.00;
    private final double DRY_36_MIN = 6.00;
    private final double DRY_48_MIN = 8.00;

    private JRadioButton noDryBtn;
    private JRadioButton dry24Btn;
    private JRadioButton dry36Btn;
    private JRadioButton dry48Btn;
    private ButtonGroup bg;

    public DryerPanel() {
        super("2. Select Dryer Cycle");
        setLayout(new GridLayout(5, 1, 5, 5));

        JLabel headerIcon = new JLabel("Dryer Duration",
                IconHelper.createIcon("DRYER", new Color(180, 85, 20), 18), JLabel.LEFT);
        headerIcon.setFont(new Font("SansSerif", Font.BOLD, 12));

        noDryBtn = new JRadioButton("No Dryer (RM 0.00)", true);
        dry24Btn = new JRadioButton("24 Minutes Express Dry (RM 4.00)");
        dry36Btn = new JRadioButton("36 Minutes Standard Dry (RM 6.00)");
        dry48Btn = new JRadioButton("48 Minutes Heavy Dry (RM 8.00)");

        noDryBtn.setOpaque(false);
        dry24Btn.setOpaque(false);
        dry36Btn.setOpaque(false);
        dry48Btn.setOpaque(false);

        bg = new ButtonGroup();
        bg.add(noDryBtn);
        bg.add(dry24Btn);
        bg.add(dry36Btn);
        bg.add(dry48Btn);

        add(headerIcon);
        add(noDryBtn);
        add(dry24Btn);
        add(dry36Btn);
        add(dry48Btn);
    }

    @Override
    public double calculateCost() {
        if (dry24Btn.isSelected()) return DRY_24_MIN;
        if (dry36Btn.isSelected()) return DRY_36_MIN;
        if (dry48Btn.isSelected()) return DRY_48_MIN;
        return NO_DRYER;
    }

    @Override
    public String getSelectionSummary() {
        if (dry24Btn.isSelected()) return "Dryer 24 Mins";
        if (dry36Btn.isSelected()) return "Dryer 36 Mins";
        if (dry48Btn.isSelected()) return "Dryer 48 Mins";
        return "No Dryer";
    }

    @Override
    public void resetPanel() {
        noDryBtn.setSelected(true);
    }
}