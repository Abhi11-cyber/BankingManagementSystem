
package banking;

import java.math.BigDecimal;
import java.util.ArrayList;

public class BankingService {

    private final Bank bank;
    private final ArrayList<Transaction> transactions;
    private final TransactionLogger logger;

    public BankingService(Bank bank) {

        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null.");
        }

        this.bank = bank;
        this.transactions = new ArrayList<>();
        this.logger = new TransactionLogger();
    }

    public void deposit(int accountNumber, BigDecimal amount) {

        Account account = bank.findAccountByNumber(accountNumber);

        account.deposit(amount);

        recordTransaction(
            new Transaction("DEPOSIT", accountNumber, 0, amount)
        );
    }

    public void withdraw(int accountNumber, BigDecimal amount) {

        Account account = bank.findAccountByNumber(accountNumber);

        account.withdraw(amount);

        recordTransaction(
            new Transaction("WITHDRAWAL", accountNumber, 0, amount)
        );
    }

    public void transferFunds(int sourceAccountNumber,
                              int destinationAccountNumber,
                              BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                "Transfer amount must be greater than zero."
            );
        }

        if (sourceAccountNumber == destinationAccountNumber) {
            throw new IllegalArgumentException(
                "Source and destination accounts must be different."
            );
        }

        Account sourceAccount =
            bank.findAccountByNumber(sourceAccountNumber);

        Account destinationAccount =
            bank.findAccountByNumber(destinationAccountNumber);

        sourceAccount.withdraw(amount);
        destinationAccount.deposit(amount);

        Transaction transaction = new Transaction(
            "FUND TRANSFER",
            sourceAccountNumber,
            destinationAccountNumber,
            amount
        );

        recordTransaction(transaction);

        System.out.println("\nFund transfer completed successfully.");
        System.out.println("From Account: " + sourceAccountNumber);
        System.out.println("To Account: " + destinationAccountNumber);
        System.out.println("Transfer Amount: " + amount.toPlainString());
    }

    private void recordTransaction(Transaction transaction) {

        transactions.add(transaction);
        logger.logTransaction(transaction);
    }

    public void displayTransactionHistory() {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
