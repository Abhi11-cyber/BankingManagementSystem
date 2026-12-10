
package banking;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("================================");

        bank bank = new bank("Abhi National Bank");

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

        System.out.println("\nBank Name: " + bank.getBankName());

        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();

        System.out.println("\n--- BANKING OPERATIONS ---");

        savingsAccount.deposit(new BigDecimal("2000.00"));
        savingsAccount.withdraw(new BigDecimal("3000.00"));

        currentAccount.withdraw(new BigDecimal("18000.00"));
        currentAccount.withdraw(new BigDecimal("5000.00"));

        System.out.println("\n--- INTEREST CALCULATION ---");

        System.out.println(
                "Savings Account Interest: "
                + savingsAccount.calculateInterest().toPlainString());

        System.out.println(
                "Current Account Interest: "
                + currentAccount.calculateInterest().toPlainString());

        System.out.println("\nPhase 3 completed successfully.");
    }
}
