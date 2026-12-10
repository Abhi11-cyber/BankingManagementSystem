
package banking;

import java.math.BigDecimal;

public class BankingService {

    private final Bank bank;

    public BankingService(Bank bank) {

        if (bank == null) {
            throw new IllegalArgumentException("Bank cannot be null.");
        }

        this.bank = bank;
    }

    public void deposit(int accountNumber, BigDecimal amount) {

        Account account = bank.findAccountByNumber(accountNumber);

        account.deposit(amount);
    }

    public void withdraw(int accountNumber, BigDecimal amount) {

        Account account = bank.findAccountByNumber(accountNumber);

        account.withdraw(amount);
    }

    public void transferFunds(
            int sourceAccountNumber,
            int destinationAccountNumber,
            BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Transfer amount must be greater than zero.");
        }

        if (sourceAccountNumber == destinationAccountNumber) {
            throw new IllegalArgumentException(
                    "Source and destination accounts must be different.");
        }

        Account sourceAccount =
                bank.findAccountByNumber(sourceAccountNumber);

        Account destinationAccount =
                bank.findAccountByNumber(destinationAccountNumber);

        // Withdraw from the source account.
        sourceAccount.withdraw(amount);

        // Deposit into the destination account.
        destinationAccount.deposit(amount);

        System.out.println("\nFund transfer completed successfully.");

        System.out.println(
                "From Account: " + sourceAccountNumber);

        System.out.println(
                "To Account: " + destinationAccountNumber);

        System.out.println(
                "Transfer Amount: " + amount.toPlainString());
    }
}
