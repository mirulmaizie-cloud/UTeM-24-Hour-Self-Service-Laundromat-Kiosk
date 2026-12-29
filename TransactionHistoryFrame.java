import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Secondary JFrame window displaying in-memory ArrayList transaction records.
 */
public class TransactionHistoryFrame extends JFrame {
    private JTable table;
    private ArrayList<LaundryTransaction> transactions;

    public TransactionHistoryFrame(ArrayList<LaundryTransaction> transactions) {
        this.transactions = transactions;
        setTitle("Self-Service Kiosk - Transaction History");
        setSize(760, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel infoLabel = new JLabel(
            "  Double-click any row below to view the full digital receipt:",
            IconHelper.createIcon("HISTORY", new Color(25, 65, 115), 16),
            JLabel.LEFT
        );
        infoLabel.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        String[] columns = {"Receipt ID", "Date/Time", "Machine", "Washer", "Dryer", "Vending", "Total (RM)", "Payment"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        DecimalFormat df = new DecimalFormat("0.00");
        for (LaundryTransaction tx : transactions) {
            model.addRow(new Object[]{
                tx.getTransactionId(),
                tx.getTimestamp(),
                "#" + tx.getMachineNo(),
                tx.getWasherSummary(),
                tx.getDryerSummary(),
                tx.getVendingSummary(),
                df.format(tx.getTotalAmount()),
                tx.getPaymentMethodName()
            });
        }

        table = new JTable(model);
        table.setRowHeight(24);

        // Mouse Event: Double-click row to inspect receipt
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && table.getSelectedRow() != -1) {
                    int idx = table.getSelectedRow();
                    LaundryTransaction selected = transactions.get(idx);
                    JTextArea area = new JTextArea(selected.printReceipt());
                    area.setFont(new Font("Monospaced", Font.PLAIN, 12));
                    area.setEditable(false);
                    JOptionPane.showMessageDialog(
                        TransactionHistoryFrame.this,
                        new JScrollPane(area),
                        "Receipt Details - " + selected.getTransactionId(),
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });

        JButton closeBtn = new JButton("Close Window", IconHelper.createIcon("EXIT", Color.DARK_GRAY, 14));
        closeBtn.addActionListener(e -> dispose());
        JPanel southPanel = new JPanel();
        southPanel.add(closeBtn);

        add(infoLabel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }
}