
package banking;

import java.math.BigDecimal;

public class CurrentAccount extends Account {

    private final BigDecimal overdraftLimit;

    public CurrentAccount(
            int accountNumber,
            Customer customer,
            BigDecimal balance,
            BigDecimal overdraftLimit) {

        super(accountNumber, customer, balance);

        if (overdraftLimit == null
                || overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Overdraft limit cannot be negative or null.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero.");
        }

        BigDecimal remainingBalance = getBalance().subtract(amount);

        if (remainingBalance.compareTo(overdraftLimit.negate()) < 0) {

            throw new InsufficientFundsException(
                    "Withdrawal denied: Overdraft limit exceeded.");
        }

        setBalance(remainingBalance);

        System.out.println("Current account withdrawal successful.");
        System.out.println(
                "Remaining Balance: " + getBalance().toPlainString());
    }

    @Override
    public BigDecimal calculateInterest() {

        return BigDecimal.ZERO;
    }

    @Override
    public void displayAccountDetails() {

        System.out.println("\n--- CURRENT ACCOUNT ---");

        super.displayAccountDetails();

        System.out.println(
                "Overdraft Limit: " + overdraftLimit.toPlainString());
    }
}
