
package banking;

public class SavingsAccount extends Account {

    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(
            int accountNumber,
            Customer customer,
            double balance,
            double minimumBalance,
            double interestRate) {

        super(accountNumber, customer, balance);

        if (minimumBalance < 0 || balance < minimumBalance) {
            throw new IllegalArgumentException(
                    "Initial balance must meet the minimum balance requirement.");
        }

        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }

        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (getBalance() - amount < minimumBalance) {
            System.out.println("Withdrawal denied: Minimum balance must be maintained.");
            return;
        }

        setBalance(getBalance() - amount);

        System.out.println("Savings account withdrawal successful.");
        System.out.println("Remaining Balance: " + getBalance());
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n--- SAVINGS ACCOUNT ---");
        super.displayAccountDetails();
        System.out.println("Minimum Balance: " + minimumBalance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
