package banking;

import java.util.ArrayList;

public class bank {

    private String bankName;

    private ArrayList<Customer> customers;

    // Constructor
    public bank(String bankName) {
        this.bankName = bankName;
        customers = new ArrayList<>();
    }

    // Register a customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer registered successfully!");
    }

    // Display all customers
    public void displayAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        System.out.println("\nRegistered Customers:");

        for (Customer customer : customers) {
            customer.displayCustomerDetails();
            System.out.println("------------------------");
        }
    }

    public String getBankName() {
        return bankName;
    }
}