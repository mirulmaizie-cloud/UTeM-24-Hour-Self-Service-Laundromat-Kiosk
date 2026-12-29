import java.text.DecimalFormat;

/**
 * Handles Cash / Token slot payment processing.
 */
public class CashPayment implements Payable {
    private double cashInserted;

    public CashPayment(double cashInserted) {
        this.cashInserted = cashInserted;
    }

    @Override
    public String getMethodName() {
        return "Cash / Coin";
    }

    @Override
    public String processPayment(double amount) {
        DecimalFormat df = new DecimalFormat("0.00");
        double change = cashInserted - amount;
        return "Method   : Cash / Coin Slot\n" +
               "Inserted : RM " + df.format(cashInserted) + "\n" +
               "Change   : RM " + df.format(change);
    }
}