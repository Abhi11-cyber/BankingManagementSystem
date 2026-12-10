
package banking;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account {

    private final BigDecimal minimumBalance;
    private final BigDecimal interestRate;

    public SavingsAccount(
            int accountNumber,
            Customer customer,
            BigDecimal balance,
            BigDecimal minimumBalance,
            BigDecimal interestRate) {

        super(accountNumber, customer, balance);

        if (minimumBalance == null
                || minimumBalance.compareTo(BigDecimal.ZERO) < 0
                || balance.compareTo(minimumBalance) < 0) {

            throw new IllegalArgumentException(
                    "Initial balance must meet minimum balance requirement.");
        }

        if (interestRate == null
                || interestRate.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Interest rate cannot be negative or null.");
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        BigDecimal remainingBalance = getBalance().subtract(amount);

        if (remainingBalance.compareTo(minimumBalance) < 0) {
            throw new InsufficientFundsException(
                    "Withdrawal denied: Minimum balance must be maintained.");
        }

        setBalance(remainingBalance);

        System.out.println("Savings account withdrawal successful.");
        System.out.println(
                "Remaining Balance: " + getBalance().toPlainString());
    }

    @Override
    public BigDecimal calculateInterest() {

        return getBalance()
                .multiply(interestRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    @Override
    public void displayAccountDetails() {

        System.out.println("\n--- SAVINGS ACCOUNT ---");
        super.displayAccountDetails();

        System.out.println(
                "Minimum Balance: " + minimumBalance.toPlainString());

        System.out.println(
                "Interest Rate: " + interestRate.toPlainString() + "%");
    }
}
