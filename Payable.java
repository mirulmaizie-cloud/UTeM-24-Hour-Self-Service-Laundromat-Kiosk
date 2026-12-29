/**
 * Interface defining payment contract for self-service kiosk methods.
 */
public interface Payable {
    String getMethodName();
    String processPayment(double amount);
}