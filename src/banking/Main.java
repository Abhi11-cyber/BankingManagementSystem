
package banking;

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
                1001, customer1, 10000.0, 2000.0, 4.5);

        Account currentAccount = new CurrentAccount(
                2001, customer2, 15000.0, 5000.0);

        System.out.println("\nBank Name: " + bank.getBankName());

        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();

        System.out.println("\n--- BANKING OPERATIONS ---");

        savingsAccount.deposit(2000);
        savingsAccount.withdraw(3000);

        currentAccount.withdraw(18000);
        currentAccount.withdraw(5000);

        System.out.println("\n--- INTEREST CALCULATION ---");

        System.out.println(
                "Savings Account Interest: "
                + savingsAccount.calculateInterest());

        System.out.println(
                "Current Account Interest: "
                + currentAccount.calculateInterest());

        System.out.println("\nPhase 2 completed successfully.");
    }
}
