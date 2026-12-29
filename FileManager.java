import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Handles local file operations (.txt receipts and .csv transaction exports).
 */
public class FileManager {
    private static final String RECEIPT_FILE = "receipts.txt";
    private static final String CSV_FILE = "transactions.csv";

    public static void appendReceiptToTxt(LaundryTransaction tx) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RECEIPT_FILE, true))) {
            writer.write(tx.printReceipt());
            writer.newLine();
            writer.newLine();
        }
    }

    public static void exportTransactionsToCsv(ArrayList<LaundryTransaction> list) throws IOException {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("No transactions available to export.");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE))) {
            writer.write("ReceiptID,DateTime,Machine,Washer,Dryer,Vending,TotalRM,PaymentMethod");
            writer.newLine();
            for (LaundryTransaction tx : list) {
                writer.write(tx.toCsvRow());
                writer.newLine();
            }
        }
    }
}