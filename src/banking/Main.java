
package banking;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("================================");

        Bank bank = new Bank("Abhi National Bank");

        Customer customer1 = new Customer(
                101, "Abhishek", "9876543210");

        Customer customer2 = new Customer(
                102, "Rahul", "9876501234");

        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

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

        bank.addAccount(savingsAccount);
        bank.addAccount(currentAccount);

        System.out.println("\nBank Name: " + bank.getBankName());

        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();

        System.out.println("\n--- BANKING OPERATIONS ---");

        try {
            savingsAccount.deposit(new BigDecimal("2000.00"));
            savingsAccount.withdraw(new BigDecimal("3000.00"));

            currentAccount.withdraw(new BigDecimal("18000.00"));

        } catch (InvalidAmountException
                | InsufficientFundsException exception) {

            System.out.println("Transaction Error: " + exception.getMessage());
        }

        System.out.println("\n--- INVALID TRANSACTION TEST ---");

        try {
            savingsAccount.deposit(new BigDecimal("-500.00"));

        } catch (InvalidAmountException exception) {
            System.out.println("Transaction Error: " + exception.getMessage());
        }

        System.out.println("\n--- INSUFFICIENT FUNDS TEST ---");

        try {
            savingsAccount.withdraw(new BigDecimal("10000.00"));

        } catch (InsufficientFundsException exception) {
            System.out.println("Transaction Error: " + exception.getMessage());
        }

        System.out.println("\n--- ACCOUNT SEARCH TEST ---");

        try {
            Account foundAccount = bank.findAccountByNumber(1001);

            System.out.println(
                    "Account found successfully: "
                    + foundAccount.getAccountNumber());

        } catch (AccountNotFoundException exception) {
            System.out.println("Search Error: " + exception.getMessage());
        }

        try {
            bank.findAccountByNumber(9999);

        } catch (AccountNotFoundException exception) {
            System.out.println("Search Error: " + exception.getMessage());
        }

        System.out.println("\n--- INTEREST CALCULATION ---");

        System.out.println(
                "Savings Account Interest: "
                + savingsAccount.calculateInterest().toPlainString());

        System.out.println(
                "Current Account Interest: "
                + currentAccount.calculateInterest().toPlainString());

        System.out.println("\nPhase 4 completed successfully.");
    }
}
