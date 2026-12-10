
package banking;

import java.math.BigDecimal;

public abstract class Account {

    private final int accountNumber;
    private final Customer customer;
    private BigDecimal balance;

    public Account(int accountNumber, Customer customer, BigDecimal balance) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        if (balance == null || balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative or null.");
        }

        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    protected void setBalance(BigDecimal balance) {
        if (balance == null) {
            throw new IllegalArgumentException("Balance cannot be null.");
        }

        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero.");
        }

        balance = balance.add(amount);

        System.out.println("Deposit successful.");
        System.out.println("Updated Balance: " + balance.toPlainString());
    }

    public abstract void withdraw(BigDecimal amount);

    public abstract BigDecimal calculateInterest();

    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customer.getCustomerName());
        System.out.println("Account Balance: " + balance.toPlainString());
    }
}
