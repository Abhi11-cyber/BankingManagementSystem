package banking;

public class CurrentAccount extends Account {

    private double overdraftLimit;

    public CurrentAccount(
            int accountNumber,
            Customer customer,
            double balance,
            double overdraftLimit) {

        super(accountNumber, customer, balance);

        if (overdraftLimit < 0) {
            throw new IllegalArgumentException(
                    "Overdraft limit cannot be negative.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (getBalance() - amount < -overdraftLimit) {
            System.out.println("Withdrawal denied: Overdraft limit exceeded.");
            return;
        }

        setBalance(getBalance() - amount);

        System.out.println("Current account withdrawal successful.");
        System.out.println("Remaining Balance: " + getBalance());
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\n--- CURRENT ACCOUNT ---");
        super.displayAccountDetails();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}
