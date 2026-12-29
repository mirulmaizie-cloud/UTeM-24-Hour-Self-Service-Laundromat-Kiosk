import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

/**
 * Modal dialog displaying live availability of the 12 self-service machines.
 */
public class MachineStatusDialog extends JDialog {
    public MachineStatusDialog(JFrame parent, Iterable<LaundryTransaction> transactions) {
        super(parent, "24-Hour Laundromat Machine Availability", true);
        setSize(520, 320);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        Set<Integer> busyMachines = new HashSet<>();
        for (LaundryTransaction tx : transactions) {
            busyMachines.add(tx.getMachineNo());
        }

        JPanel gridPanel = new JPanel(new GridLayout(3, 4, 8, 8));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 1; i <= 12; i++) {
            boolean isBusy = busyMachines.contains(i);
            JLabel machineCard = new JLabel(
                "<html><center><b>Machine #" + i + "</b><br>" +
                (isBusy ? "IN USE" : "AVAILABLE") + "</center></html>",
                IconHelper.createIcon("MACHINE", isBusy ? Color.RED : new Color(34, 139, 34), 16),
                JLabel.CENTER
            );
            machineCard.setOpaque(true);
            machineCard.setBackground(isBusy ? new Color(255, 230, 230) : new Color(230, 255, 230));
            machineCard.setBorder(BorderFactory.createLineBorder(isBusy ? Color.RED : new Color(34, 139, 34)));
            gridPanel.add(machineCard);
        }

        JButton okBtn = new JButton("OK");
        okBtn.addActionListener(e -> dispose());
        JPanel bottom = new JPanel();
        bottom.add(okBtn);

        add(new JLabel("  Live Machine Floor Map (Machines #1 - #12):", JLabel.LEFT), BorderLayout.NORTH);
        add(gridPanel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
    }
}