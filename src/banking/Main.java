
package banking;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("================================");

        // Create bank.
        Bank bank = new Bank("Abhi National Bank");

        // Register customers.
        Customer customer1 = new Customer(
                101, "Abhishek", "9876543210");

        Customer customer2 = new Customer(
                102, "Rahul", "9876501234");

        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

        // Create accounts.
        Account savingsAccount = new SavingsAccount(
                1001,
                customer1,
                new BigDecimal("10000.00"),
                new BigDecimal("2000.00"),
                new BigDecimal("4.5"));

        Account currentAccount = new CurrentAccount(
                2001,
                customer2,
                new BigDecimal("15000.00"),
                new BigDecimal("5000.00"));

        // Register accounts.
        bank.addAccount(savingsAccount);
        bank.addAccount(currentAccount);

        // Create banking service.
        BankingService bankingService = new BankingService(bank);

        System.out.println("\nBank Name: " + bank.getBankName());

        // Display account information.
        bank.displayAllAccounts();

        System.out.println("\n--- DEPOSIT TEST ---");

        try {
            bankingService.deposit(
                    1001, new BigDecimal("2000.00"));

        } catch (InvalidAmountException
                | AccountNotFoundException exception) {

            System.out.println("Error: " + exception.getMessage());
        }

        System.out.println("\n--- WITHDRAWAL TEST ---");

        try {
            bankingService.withdraw(
                    1001, new BigDecimal("3000.00"));

        } catch (InvalidAmountException
                | InsufficientFundsException
                | AccountNotFoundException exception) {

            System.out.println("Error: " + exception.getMessage());
        }

        System.out.println("\n--- FUND TRANSFER TEST ---");

        try {
            bankingService.transferFunds(
                    1001,
                    2001,
                    new BigDecimal("1000.00"));

        } catch (InvalidAmountException
                | InsufficientFundsException
                | AccountNotFoundException
                | IllegalArgumentException exception) {

            System.out.println("Transfer Error: " + exception.getMessage());
        }

        System.out.println("\n--- FAILED TRANSFER TEST ---");

        try {
            bankingService.transferFunds(
                    1001,
                    2001,
                    new BigDecimal("10000.00"));

        } catch (InvalidAmountException
                | InsufficientFundsException
                | AccountNotFoundException
                | IllegalArgumentException exception) {

            System.out.println("Transfer Error: " + exception.getMessage());
        }

        System.out.println("\n--- FINAL ACCOUNT DETAILS ---");

        bank.displayAllAccounts();

        System.out.println("\n--- INTEREST CALCULATION ---");

        System.out.println(
                "Savings Account Interest: "
                + savingsAccount.calculateInterest().toPlainString());

        System.out.println(
                "Current Account Interest: "
                + currentAccount.calculateInterest().toPlainString());

        System.out.println("\nPhase 5 completed successfully.");
    }
}
