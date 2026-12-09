package  banking;

public class Main {

    public static void main(String[] args) {

        // Create Bank object
        bank bank = new bank("Abhi National Bank");

        // Create Customer objects
        Customer customer1 = new Customer(
                101,
                "Abhishek",
                "9876543210"
        );

        Customer customer2 = new Customer(
                102,
                "Rahul",
                "9876501234"
        );

        // Register customers
        System.out.println("================================");
        System.out.println("     BANKING MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println("Bank Name: " + bank.getBankName());

        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

        // Display registered customers
        bank.displayAllCustomers();

        System.out.println("Phase 1 completed successfully!");
    }
}
