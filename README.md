# Banking Management System

A console-based Banking Management System developed using Java. This project demonstrates object-oriented programming, account management, monetary calculations using `BigDecimal`, exception handling, fund transfers, and transaction logging.

## Features

- **Account Management:** Register customers and savings/current accounts.
- **Deposit:** Deposit money into registered accounts.
- **Withdrawal:** Withdraw money with account-specific validation.
- **Fund Transfer:** Transfer money between registered accounts.
- **Savings Account:** Maintain a minimum balance and calculate interest.
- **Current Account:** Support withdrawals within a configured overdraft limit.
- **Transaction History:** View successful transactions during the current application session.
- **Transaction Logging:** Save successful transactions to `transactions.log`.
- **Exception Handling:** Handle invalid amounts, insufficient funds, and account-not-found errors.
- **Interactive Console Menu:** Perform banking operations through a menu-driven interface.

## Technologies Used

- Java
- Java Collections Framework (`ArrayList`)
- `BigDecimal` for monetary calculations
- Java Exception Handling
- Java I/O (`FileWriter`)
- `LocalDateTime` for transaction timestamps
- Git and GitHub

## Project Structure

```text
BankingManagementSystem/
│
├── src/
│   └── banking/
│       ├── Main.java
│       ├── Bank.java
│       ├── Customer.java
│       ├── Account.java
│       ├── SavingsAccount.java
│       ├── CurrentAccount.java
│       ├── BankingService.java
│       ├── Transaction.java
│       ├── TransactionLogger.java
│       ├── InvalidAmountException.java
│       ├── InsufficientFundsException.java
│       └── AccountNotFoundException.java
│
├── out/
├── .gitignore
└── README.md
```

`transactions.log` is generated automatically when successful transactions are recorded.

## Prerequisites

- Java Development Kit (JDK 8 or later)
- Visual Studio Code or another Java-compatible IDE
- Git (optional, for version control)

## How to Run

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Open the project directory

```bash
cd BankingManagementSystem
```

### 3. Compile the Java source files

Run this command from the project root:

```powershell
javac -d out src\banking\*.java
```

### 4. Run the application

```powershell
java -cp out banking.Main
```

## Sample Accounts

The application initializes two sample customers and accounts for demonstration.

| Account Number | Account Type | Initial Balance |
|---|---|---:|
| 1001 | Savings Account | ₹10,000.00 |
| 2001 | Current Account | ₹15,000.00 |

**Savings Account:** Minimum balance ₹2,000.00, interest rate 4.5%.

**Current Account:** Overdraft limit ₹5,000.00.

These are demonstration accounts initialized by the application, not real bank accounts.

## Application Menu

```text
========== MAIN MENU ==========
1. Display All Accounts
2. Deposit Money
3. Withdraw Money
4. Transfer Funds
5. View Transaction History
6. Calculate Account Interest
0. Exit
===============================
```

## Object-Oriented Programming Concepts

This project demonstrates:

- **Encapsulation:** Account data is protected using private fields and controlled methods.
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend the abstract `Account` class.
- **Abstraction:** Common account operations are defined through an abstract class.
- **Polymorphism:** Different account types implement their own withdrawal and interest-calculation behavior.
- **Exception Handling:** Custom exceptions handle invalid banking operations.

## Testing and Validation

The application has been manually tested for:

- Successful deposits and withdrawals.
- Savings account minimum-balance restrictions.
- Current account overdraft restrictions.
- Successful and rejected fund transfers.
- Invalid account lookup.
- Invalid transaction amounts.
- Transaction history and file logging.

Automated unit testing with JUnit has not yet been implemented.

## Current Limitations

This is an educational console-based project, not a production banking platform.

- Account and customer data are stored in memory and reset when the application restarts.
- Transaction history displayed in the application is maintained in memory for the current session.
- Transaction records are appended to a local log file.
- Database integration, authentication, user authorization, and a graphical interface are not implemented.
- Production-grade atomic fund transfers and persistent account storage are future improvements.

## Future Enhancements

- Database integration using JDBC and MySQL.
- User authentication and role-based access.
- Persistent customer and account records.
- Automated unit testing using JUnit.
- Transaction rollback and atomic transfer processing.
- Graphical user interface or web application.

## Author

Developed as a Java learning project to practice object-oriented programming, banking operations, exception handling, and file handling.
