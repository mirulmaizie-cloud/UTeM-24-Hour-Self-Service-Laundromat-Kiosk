import java.text.DecimalFormat;
import java.util.Random;

/**
 * Handles QR E-Wallet payment processing.
 */
public class EWalletPayment implements Payable {
    private String walletProvider;

    public EWalletPayment(String walletProvider) {
        this.walletProvider = walletProvider;
    }

    @Override
    public String getMethodName() {
        return "E-Wallet";
    }

    @Override
    public String processPayment(double amount) {
        DecimalFormat df = new DecimalFormat("0.00");
        int refCode = 100000 + new Random().nextInt(900000);
        return "Method : E-Wallet (" + walletProvider + ")\n" +
               "Status : PAID (RM " + df.format(amount) + ")\n" +
               "QR Ref : #EW-" + refCode;
    }
}