
package banking;

import java.util.ArrayList;

public class Bank {

    private final String bankName;
    private final ArrayList<Customer> customers;
    private final ArrayList<Account> accounts;

    public Bank(String bankName) {
        this.bankName = bankName;
        this.customers = new ArrayList<>();
        this.accounts = new ArrayList<>();
    }

    public String getBankName() {
        return bankName;
    }

    public void addCustomer(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        customers.add(customer);
        System.out.println("Customer registered successfully!");
    }

    public void displayAllCustomers() {

        System.out.println("\nRegistered Customers:");

        for (Customer customer : customers) {
            System.out.println("Customer ID: " + customer.getCustomerId());
            System.out.println("Customer Name: " + customer.getCustomerName());
            System.out.println("Phone Number: " + customer.getPhoneNumber());
            System.out.println("------------------------");
        }
    }

    public void addAccount(Account account) {

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        for (Account existingAccount : accounts) {
            if (existingAccount.getAccountNumber()
                    == account.getAccountNumber()) {

                throw new IllegalArgumentException(
                        "Account number already exists.");
            }
        }

        accounts.add(account);
        System.out.println("Account registered successfully!");
    }

    public Account findAccountByNumber(int accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        throw new AccountNotFoundException(
                "Account not found: " + accountNumber);
    }


public void displayAllAccounts() {

    System.out.println("\n--- ALL BANK ACCOUNTS ---");

    if (accounts.isEmpty()) {
        System.out.println("No accounts registered.");
        return;
    }

    for (Account account : accounts) {
        account.displayAccountDetails();
        System.out.println("----------------------------");
    }
}


}
