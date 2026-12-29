import javax.swing.*;
import java.awt.*;

/**
 * Panel for selecting washing machine capacity and water temperature.
 */
public class WasherPanel extends ServicePanel {
    private final double WASHER_10KG = 5.00;
    private final double WASHER_16KG = 8.00;
    private final double WASHER_28KG = 12.00;
    private final double HOT_WATER_ADDON = 1.50;

    private JRadioButton btn10kg;
    private JRadioButton btn16kg;
    private JRadioButton btn28kg;
    private ButtonGroup bg;
    private JComboBox<String> tempBox;

    public WasherPanel() {
        super("1. Select Washer & Water Temp");
        setLayout(new GridLayout(6, 1, 5, 5));

        JLabel headerIcon = new JLabel("Washer Capacity",
                IconHelper.createIcon("WASHER", new Color(25, 65, 115), 18), JLabel.LEFT);
        headerIcon.setFont(new Font("SansSerif", Font.BOLD, 12));

        btn10kg = new JRadioButton("10kg Standard Washer (RM 5.00)", true);
        btn16kg = new JRadioButton("16kg Large Washer (RM 8.00)");
        btn28kg = new JRadioButton("28kg Extra-Large Washer (RM 12.00)");

        btn10kg.setOpaque(false);
        btn16kg.setOpaque(false);
        btn28kg.setOpaque(false);

        bg = new ButtonGroup();
        bg.add(btn10kg);
        bg.add(btn16kg);
        bg.add(btn28kg);

        String[] temps = {
            "Cold Water (Free)",
            "Warm Water (Free)",
            "Hot Water (+RM 1.50)"
        };
        tempBox = new JComboBox<>(temps);

        add(headerIcon);
        add(btn10kg);
        add(btn16kg);
        add(btn28kg);
        add(new JLabel("Water Temperature:"));
        add(tempBox);
    }

    @Override
    public double calculateCost() {
        double cost = 0.0;
        if (btn10kg.isSelected()) cost = WASHER_10KG;
        else if (btn16kg.isSelected()) cost = WASHER_16KG;
        else if (btn28kg.isSelected()) cost = WASHER_28KG;

        if (tempBox.getSelectedIndex() == 2) {
            cost += HOT_WATER_ADDON;
        }
        return cost;
    }

    @Override
    public String getSelectionSummary() {
        String machine = btn10kg.isSelected() ? "10kg Washer"
                       : btn16kg.isSelected() ? "16kg Washer"
                       : "28kg Washer";
        return machine + " [" + tempBox.getSelectedItem() + "]";
    }

    @Override
    public void resetPanel() {
        btn10kg.setSelected(true);
        tempBox.setSelectedIndex(0);
    }
}