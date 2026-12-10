package banking;

import java.io.FileWriter;
import java.io.IOException;

public class TransactionLogger {

    private static final String FILE_NAME = "transactions.log";

    public void logTransaction(Transaction transaction) {

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {

            writer.write(transaction.toString());
            writer.write(System.lineSeparator());

        } catch (IOException e) {

            System.out.println(
                "Warning: Transaction could not be saved to log file."
            );

            System.out.println("Reason: " + e.getMessage());
        }
    }
}
