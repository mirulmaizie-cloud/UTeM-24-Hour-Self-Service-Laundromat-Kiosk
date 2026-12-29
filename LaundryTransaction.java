import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * Encapsulates a self-service laundry transaction record.
 */
public class LaundryTransaction {
    private String transactionId;
    private String timestamp;
    private int machineNo;
    private String washerSummary;
    private String dryerSummary;
    private String vendingSummary;
    private double totalAmount;
    private Payable paymentMethod;
    private String receiptText;

    public LaundryTransaction(String washerSummary, String dryerSummary,
                              String vendingSummary, double totalAmount, Payable paymentMethod) {
        this.transactionId = "LND-" + (1000 + new Random().nextInt(9000));
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        this.machineNo = 1 + new Random().nextInt(12);
        this.washerSummary = washerSummary;
        this.dryerSummary = dryerSummary;
        this.vendingSummary = vendingSummary;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.receiptText = buildReceipt();
    }

    private String buildReceipt() {
        DecimalFormat df = new DecimalFormat("0.00");
        return "========================================\n" +
               "   UTeM 24-HR SELF-SERVICE LAUNDROMAT   \n" +
               "========================================\n" +
               "Receipt ID : " + transactionId + "\n" +
               "Date/Time  : " + timestamp + "\n" +
               "Assigned Machine : Machine #" + machineNo + "\n" +
               "----------------------------------------\n" +
               "- Washer  : " + washerSummary + "\n" +
               "- Dryer   : " + dryerSummary + "\n" +
               "- Vending : " + vendingSummary + "\n" +
               "----------------------------------------\n" +
               "TOTAL PAID : RM " + df.format(totalAmount) + "\n" +
               paymentMethod.processPayment(totalAmount) + "\n" +
               "========================================\n" +
               "  Please load laundry into Machine #" + machineNo + "\n" +
               "      Thank you for using our kiosk!    ";
    }

    public String getTransactionId() { return transactionId; }
    public String getTimestamp() { return timestamp; }
    public int getMachineNo() { return machineNo; }
    public String getWasherSummary() { return washerSummary; }
    public String getDryerSummary() { return dryerSummary; }
    public String getVendingSummary() { return vendingSummary; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMethodName() { return paymentMethod.getMethodName(); }
    public String printReceipt() { return receiptText; }

    public String toCsvRow() {
        DecimalFormat df = new DecimalFormat("0.00");
        return String.format("%s,%s,Machine #%d,\"%s\",\"%s\",\"%s\",%s,%s",
                transactionId, timestamp, machineNo, washerSummary, dryerSummary,
                vendingSummary, df.format(totalAmount), paymentMethod.getMethodName());
    }
}