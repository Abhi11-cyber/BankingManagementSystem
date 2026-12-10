
package banking;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final LocalDateTime timestamp;
    private final String transactionType;
    private final int accountNumber;
    private final int destinationAccountNumber;
    private final BigDecimal amount;

    public Transaction(String transactionType,
                       int accountNumber,
                       int destinationAccountNumber,
                       BigDecimal amount) {

        this.timestamp = LocalDateTime.now();
        this.transactionType = transactionType;
        this.accountNumber = accountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
        this.amount = amount;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String details = timestamp.format(formatter)
                + " | " + transactionType
                + " | Account: " + accountNumber;

        if (destinationAccountNumber != 0) {
            details += " | Destination Account: "
                    + destinationAccountNumber;
        }

        details += " | Amount: ₹" + amount.toPlainString();

        return details;
    }
}
