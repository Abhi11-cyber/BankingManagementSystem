
package banking;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Bank bank = new Bank("Abhi National Bank");

        Customer customer1 =
            new Customer(101, "Abhishek", "9876543210");

        Customer customer2 =
            new Customer(102, "Rahul", "9876501234");

        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

        SavingsAccount savingsAccount =
            new SavingsAccount(
                1001,
                customer1,
                new BigDecimal("10000.00"),
                new BigDecimal("2000.00"),
                new BigDecimal("4.5")
            );

        CurrentAccount currentAccount =
            new CurrentAccount(
                2001,
                customer2,
                new BigDecimal("15000.00"),
                new BigDecimal("5000.00")
            );

        bank.addAccount(savingsAccount);
        bank.addAccount(currentAccount);

        BankingService service = new BankingService(bank);

        System.out.println("================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("Welcome to " + bank.getBankName());

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInteger("Enter your choice: ");

            try {

                switch (choice) {

                    case 1:
                        bank.displayAllAccounts();
                        break;

                    case 2:
                        performDeposit(service);
                        break;

                    case 3:
                        performWithdrawal(service);
                        break;

                    case 4:
                        performTransfer(service);
                        break;

                    case 5:
                        service.displayTransactionHistory();
                        break;

                    case 6:
                        displayInterest(bank);
                        break;

                    case 0:
                        running = false;
                        System.out.println(
                            "\nThank you for using "
                            + bank.getBankName() + "."
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice. Please select a valid option."
                        );
                }

            } catch (RuntimeException e) {

                System.out.println("\nOperation Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Display All Accounts");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Funds");
        System.out.println("5. View Transaction History");
        System.out.println("6. Calculate Account Interest");
        System.out.println("0. Exit");
        System.out.println("===============================");
    }

    private static void performDeposit(BankingService service) {

        System.out.println("\n--- DEPOSIT MONEY ---");

        int accountNumber =
            readInteger("Enter account number: ");

        BigDecimal amount =
            readAmount("Enter deposit amount: ");

        service.deposit(accountNumber, amount);
    }

    private static void performWithdrawal(BankingService service) {

        System.out.println("\n--- WITHDRAW MONEY ---");

        int accountNumber =
            readInteger("Enter account number: ");

        BigDecimal amount =
            readAmount("Enter withdrawal amount: ");

        service.withdraw(accountNumber, amount);
    }

    private static void performTransfer(BankingService service) {

        System.out.println("\n--- FUND TRANSFER ---");

        int sourceAccount =
            readInteger("Enter source account number: ");

        int destinationAccount =
            readInteger("Enter destination account number: ");

        BigDecimal amount =
            readAmount("Enter transfer amount: ");

        service.transferFunds(
            sourceAccount,
            destinationAccount,
            amount
        );
    }

    private static void displayInterest(Bank bank) {

        System.out.println("\n--- ACCOUNT INTEREST ---");

        for (int accountNumber : new int[]{1001, 2001}) {

            Account account =
                bank.findAccountByNumber(accountNumber);

            System.out.println(
                "Account " + accountNumber
                + " Interest: ₹"
                + account.calculateInterest().toPlainString()
            );
        }
    }

    private static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Please enter a whole number."
                );
            }
        }
    }

    private static BigDecimal readAmount(String message) {

        while (true) {

            System.out.print(message);

            try {
                return new BigDecimal(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid amount. Please enter a valid number."
                );
            }
        }
    }
}
