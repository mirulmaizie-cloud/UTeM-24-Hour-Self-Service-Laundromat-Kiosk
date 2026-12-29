import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Main GUI window for the 24-Hour Self-Service Laundromat Kiosk.
 */
public class LaundromatKioskGUI extends JFrame {
    private BannerPanel banner;
    private WasherPanel washerPanel;
    private DryerPanel dryerPanel;
    private VendingPanel vendingPanel;
    private ServicePanel[] servicePanels;

    private JRadioButton ewalletBtn;
    private JRadioButton cashBtn;
    private JButton payButton;
    private JButton resetButton;
    private JButton exitButton;
    private JLabel statusBarLabel;

    // In-memory data structure as required by project instructions
    private ArrayList<LaundryTransaction> transactionList;
    private LaundryTransaction latestTransaction;

    public LaundromatKioskGUI() {
        transactionList = new ArrayList<>();

        setTitle("UTeM 24-Hour Self-Service Laundromat Kiosk");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // 1. Setup Menu Bar (4 Menus, 2 Submenus each)
        setJMenuBar(buildMenuBar());

        // 2. Top Container: Banner + Quick Access Toolbar #1
        JPanel northContainer = new JPanel(new BorderLayout());
        banner = new BannerPanel();
        northContainer.add(banner, BorderLayout.NORTH);
        northContainer.add(buildPrimaryToolBar(), BorderLayout.SOUTH);

        // 3. Center Panels (Polymorphic ServicePanel array)
        washerPanel = new WasherPanel();
        dryerPanel = new DryerPanel();
        vendingPanel = new VendingPanel();
        servicePanels = new ServicePanel[]{washerPanel, dryerPanel, vendingPanel};

        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(8, 10, 5, 10));
        centerPanel.add(washerPanel);
        centerPanel.add(dryerPanel);
        centerPanel.add(vendingPanel);

        // 4. South Container: Payment Controls + Status Toolbar #2
        JPanel southContainer = new JPanel(new BorderLayout());
        southContainer.add(buildControlPanel(), BorderLayout.CENTER);
        southContainer.add(buildSecondaryStatusToolBar(), BorderLayout.SOUTH);

        add(northContainer, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(southContainer, BorderLayout.SOUTH);

        pack();
        setMinimumSize(new Dimension(880, 540));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Builds JMenuBar with 4 menus and 2 submenus each + Keyboard Accelerators.
     */
    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menu 1: File
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem saveReceiptItem = new JMenuItem("Save Last Receipt (.txt)",
                IconHelper.createIcon("SAVE", new Color(25, 65, 115), 14));
        saveReceiptItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        saveReceiptItem.addActionListener(e -> handleSaveReceipt());

        JMenuItem exitItem = new JMenuItem("Exit Kiosk",
                IconHelper.createIcon("EXIT", Color.RED, 14));
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(saveReceiptItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Menu 2: Machine
        JMenu machineMenu = new JMenu("Machine");
        machineMenu.setMnemonic(KeyEvent.VK_M);

        JMenuItem checkMachineItem = new JMenuItem("Check Machine Availability",
                IconHelper.createIcon("MACHINE", new Color(34, 139, 34), 14));
        checkMachineItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_M, InputEvent.CTRL_DOWN_MASK));
        checkMachineItem.addActionListener(e -> new MachineStatusDialog(this, transactionList).setVisible(true));

        JMenuItem resetItem = new JMenuItem("Reset All Selections",
                IconHelper.createIcon("RESET", new Color(180, 85, 20), 14));
        resetItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK));
        resetItem.addActionListener(e -> handleReset());

        machineMenu.add(checkMachineItem);
        machineMenu.add(resetItem);

        // Menu 3: History
        JMenu historyMenu = new JMenu("History");
        historyMenu.setMnemonic(KeyEvent.VK_H);

        JMenuItem viewHistoryItem = new JMenuItem("View Transaction History",
                IconHelper.createIcon("HISTORY", new Color(25, 65, 115), 14));
        viewHistoryItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK));
        viewHistoryItem.addActionListener(e -> handleOpenHistory());

        JMenuItem exportCsvItem = new JMenuItem("Export History to CSV (.csv)",
                IconHelper.createIcon("CSV", new Color(34, 139, 34), 14));
        exportCsvItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK));
        exportCsvItem.addActionListener(e -> handleExportCsv());

        historyMenu.add(viewHistoryItem);
        historyMenu.add(exportCsvItem);

        // Menu 4: Help
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_P);

        JMenuItem guideItem = new JMenuItem("How to Use Kiosk",
                IconHelper.createIcon("HELP", new Color(25, 65, 115), 14));
        guideItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        guideItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "1. Select Washer capacity & water temperature.\n" +
                "2. Select Dryer duration (optional).\n" +
                "3. Tick Detergent/Softener vending packs (optional).\n" +
                "4. Choose E-Wallet or Cash and click Confirm & Pay.",
                "Self-Service Kiosk Guide", JOptionPane.INFORMATION_MESSAGE));

        JMenuItem aboutItem = new JMenuItem("About System",
                IconHelper.createIcon("ABOUT", new Color(25, 65, 115), 14));
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "UTeM 24-Hour Self-Service Laundromat Kiosk\n" +
                "Object Oriented Programming Mini Project (Sem 1 2026/2027)\n" +
                "Developed in Java Swing with Full OOP Architecture.",
                "About System", JOptionPane.INFORMATION_MESSAGE));

        helpMenu.add(guideItem);
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(machineMenu);
        menuBar.add(historyMenu);
        menuBar.add(helpMenu);
        return menuBar;
    }

    /**
     * Toolbar #1: Quick Action Bar
     */
    private JToolBar buildPrimaryToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(new Color(240, 244, 248));

        JButton tbNew = new JButton("New Order", IconHelper.createIcon("RESET", new Color(25, 65, 115), 16));
        JButton tbMachines = new JButton("Machine Map", IconHelper.createIcon("MACHINE", new Color(34, 139, 34), 16));
        JButton tbHistory = new JButton("History", IconHelper.createIcon("HISTORY", new Color(25, 65, 115), 16));
        JButton tbSave = new JButton("Save Receipt", IconHelper.createIcon("SAVE", new Color(180, 85, 20), 16));
        JButton tbCsv = new JButton("Export CSV", IconHelper.createIcon("CSV", new Color(34, 139, 34), 16));

        tbNew.addActionListener(e -> handleReset());
        tbMachines.addActionListener(e -> new MachineStatusDialog(this, transactionList).setVisible(true));
        tbHistory.addActionListener(e -> handleOpenHistory());
        tbSave.addActionListener(e -> handleSaveReceipt());
        tbCsv.addActionListener(e -> handleExportCsv());

        toolBar.add(tbNew);
        toolBar.addSeparator();
        toolBar.add(tbMachines);
        toolBar.add(tbHistory);
        toolBar.addSeparator();
        toolBar.add(tbSave);
        toolBar.add(tbCsv);
        return toolBar;
    }

    /**
     * Toolbar #2: Live Status & Keyboard Shortcut Indicator Bar
     */
    private JToolBar buildSecondaryStatusToolBar() {
        JToolBar statusToolBar = new JToolBar();
        statusToolBar.setFloatable(false);
        statusToolBar.setBackground(new Color(235, 238, 242));

        statusBarLabel = new JLabel(" Ready | Shortcuts: Ctrl+S (Save), Ctrl+H (History), Ctrl+M (Machines), F1 (Help)");
        statusBarLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        statusToolBar.add(statusBarLabel);
        return statusToolBar;
    }

    private JPanel buildControlPanel() {
        JPanel container = new JPanel(new BorderLayout(5, 5));
        container.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 10));

        JPanel paymentPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        paymentPanel.setBorder(BorderFactory.createTitledBorder("4. Select Payment Method"));

        ewalletBtn = new JRadioButton("E-Wallet (TnG / DuitNow QR)", true);
        cashBtn = new JRadioButton("Cash / Coin Slot");

        JLabel payIcon = new JLabel(IconHelper.createIcon("EWALLET", new Color(25, 65, 115), 18));

        ButtonGroup payGroup = new ButtonGroup();
        payGroup.add(ewalletBtn);
        payGroup.add(cashBtn);

        paymentPanel.add(payIcon);
        paymentPanel.add(ewalletBtn);
        paymentPanel.add(cashBtn);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        payButton = new JButton("Confirm & Pay", IconHelper.createIcon("PAY", Color.WHITE, 16));
        resetButton = new JButton("Reset Selection", IconHelper.createIcon("RESET", Color.DARK_GRAY, 16));
        exitButton = new JButton("Exit Kiosk", IconHelper.createIcon("EXIT", Color.RED, 16));

        payButton.setBackground(new Color(34, 139, 34));
        payButton.setForeground(Color.WHITE);
        payButton.setFocusPainted(false);

        // Mouse Event on primary action button
        payButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                payButton.setBackground(new Color(25, 115, 25));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                payButton.setBackground(new Color(34, 139, 34));
            }
        });

        payButton.addActionListener(e -> handleCheckout());
        resetButton.addActionListener(e -> handleReset());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(payButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(exitButton);

        container.add(paymentPanel, BorderLayout.NORTH);
        container.add(buttonPanel, BorderLayout.SOUTH);
        return container;
    }

    private void handleCheckout() {
        try {
            double totalCost = 0.0;
            for (ServicePanel panel : servicePanels) {
                totalCost += panel.calculateCost();
            }

            if (totalCost <= 0.0) {
                throw new IllegalArgumentException("Please select at least one washer or dryer service.");
            }

            Payable paymentMethod;
            if (ewalletBtn.isSelected()) {
                paymentMethod = new EWalletPayment("DuitNow / TnG eWallet");
            } else {
                Double cashInserted = showCashInputDialog(totalCost);
                if (cashInserted == null) return;
                paymentMethod = new CashPayment(cashInserted);
            }

            LaundryTransaction transaction = new LaundryTransaction(
                washerPanel.getSelectionSummary(),
                dryerPanel.getSelectionSummary(),
                vendingPanel.getSelectionSummary(),
                totalCost,
                paymentMethod
            );

            transactionList.add(transaction);
            latestTransaction = transaction;
            FileManager.appendReceiptToTxt(transaction);

            statusBarLabel.setText(" Last Transaction: " + transaction.getTransactionId() +
                    " saved to receipts.txt | Total Records: " + transactionList.size());

            JTextArea receiptArea = new JTextArea(transaction.printReceipt());
            receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            receiptArea.setEditable(false);

            JOptionPane.showMessageDialog(
                this,
                new JScrollPane(receiptArea),
                "Self-Service Kiosk Receipt",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to save receipt file: " + ex.getMessage(),
                    "File I/O Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Unexpected error: " + ex.getMessage(),
                    "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Custom Cash Input Dialog with real-time Keyboard Event (KeyListener) validation & change calculation.
     */
    private Double showCashInputDialog(double totalCost) {
        DecimalFormat df = new DecimalFormat("0.00");
        JTextField cashField = new JTextField(10);
        JLabel liveChangeLabel = new JLabel("Change: RM 0.00");
        liveChangeLabel.setForeground(new Color(25, 65, 115));

        // Keyboard Event: Allow only numeric keys & calculate change live on keyReleased
        cashField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume(); // Block non-numeric characters
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                try {
                    double entered = Double.parseDouble(cashField.getText().trim());
                    double diff = entered - totalCost;
                    if (diff >= 0) {
                        liveChangeLabel.setText("Change: RM " + df.format(diff));
                        liveChangeLabel.setForeground(new Color(34, 139, 34));
                    } else {
                        liveChangeLabel.setText("Short by: RM " + df.format(Math.abs(diff)));
                        liveChangeLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
                    liveChangeLabel.setText("Change: RM 0.00");
                }
            }
        });

        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.add(new JLabel("Total Payable: RM " + df.format(totalCost)));
        panel.add(cashField);
        panel.add(liveChangeLabel);

        int result = JOptionPane.showConfirmDialog(
            this, panel, "Insert Cash / Coins (RM)",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) return null;

        try {
            double cash = Double.parseDouble(cashField.getText().trim());
            if (cash < totalCost) {
                throw new IllegalArgumentException("Insufficient cash! Minimum required: RM " + df.format(totalCost));
            }
            return cash;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid cash amount entered.");
        }
    }

    private void handleSaveReceipt() {
        try {
            if (latestTransaction == null) {
                throw new IllegalArgumentException("No recent transaction to save. Complete an order first.");
            }
            FileManager.appendReceiptToTxt(latestTransaction);
            JOptionPane.showMessageDialog(this, "Receipt saved to receipts.txt successfully!",
                    "File Saved", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleOpenHistory() {
        try {
            if (transactionList.isEmpty()) {
                throw new IllegalArgumentException("No transactions recorded yet in this session.");
            }
            new TransactionHistoryFrame(transactionList).setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "History Empty", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleExportCsv() {
        try {
            FileManager.exportTransactionsToCsv(transactionList);
            JOptionPane.showMessageDialog(this, "All transactions exported to transactions.csv!",
                    "CSV Export Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleReset() {
        for (ServicePanel panel : servicePanels) {
            panel.resetPanel();
        }
        ewalletBtn.setSelected(true);
        statusBarLabel.setText(" Selections reset to default.");
    }
}