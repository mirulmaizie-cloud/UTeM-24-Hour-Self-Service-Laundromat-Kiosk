import javax.swing.*;
import java.awt.*;

/**
 * Panel for selecting single-use detergent and softener vending packs.
 */
public class VendingPanel extends ServicePanel {
    private final double DETERGENT_PRICE = 1.50;
    private final double SOFTENER_PRICE = 1.50;
    private final double PODS_PRICE = 2.50;

    private JCheckBox detergentBox;
    private JCheckBox softenerBox;
    private JCheckBox podsBox;

    public VendingPanel() {
        super("3. Detergent Vending (Optional)");
        setLayout(new GridLayout(4, 1, 5, 5));

        JLabel headerIcon = new JLabel("Vending Supplies",
                IconHelper.createIcon("VENDING", new Color(34, 139, 34), 18), JLabel.LEFT);
        headerIcon.setFont(new Font("SansSerif", Font.BOLD, 12));

        detergentBox = new JCheckBox("Liquid Detergent Pack (RM 1.50)");
        softenerBox = new JCheckBox("Fabric Softener Pack (RM 1.50)");
        podsBox = new JCheckBox("Anti-Bacterial Pods (RM 2.50)");

        detergentBox.setOpaque(false);
        softenerBox.setOpaque(false);
        podsBox.setOpaque(false);

        add(headerIcon);
        add(detergentBox);
        add(softenerBox);
        add(podsBox);
    }

    @Override
    public double calculateCost() {
        double cost = 0.0;
        if (detergentBox.isSelected()) cost += DETERGENT_PRICE;
        if (softenerBox.isSelected()) cost += SOFTENER_PRICE;
        if (podsBox.isSelected()) cost += PODS_PRICE;
        return cost;
    }

    @Override
    public String getSelectionSummary() {
        StringBuilder sb = new StringBuilder();
        if (detergentBox.isSelected()) sb.append("Detergent, ");
        if (softenerBox.isSelected()) sb.append("Softener, ");
        if (podsBox.isSelected()) sb.append("Pods, ");
        if (sb.length() == 0) return "No Vending";
        return sb.substring(0, sb.length() - 2);
    }

    @Override
    public void resetPanel() {
        detergentBox.setSelected(false);
        softenerBox.setSelected(false);
        podsBox.setSelected(false);
    }
}