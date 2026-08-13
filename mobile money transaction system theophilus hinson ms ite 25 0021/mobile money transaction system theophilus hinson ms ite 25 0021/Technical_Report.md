# Technical Report

## Mobile Money Transaction System

**Student Name:** Theophilus Hinson  
**Registration Number:** MS/ITE/25/0021  
**Course:** INF811D Object Oriented Programming  
**Project Topic:** Mobile Money Transaction System  
**Project Type:** Java Swing Desktop Application  
**Submission Date:** July 2026

---

## Table of Contents

1. Title Page
2. Introduction
3. Problem Statement
4. Aim and Objectives
5. Scope of the System
6. System Requirements
7. System Design
8. Description of Classes and Methods
9. GUI Design Explanation
10. OOP Concepts Implemented
11. Testing and Validation
12. Challenges and Solutions
13. Conclusion
14. Recommendations
15. References

---

## 1. Title Page

The project is titled **Mobile Money Transaction System**. It is a Java Swing desktop application that simulates customer wallet registration and common mobile money transactions such as deposits, withdrawals, transfers, balance updates, transaction fees, and receipts.

---

## 2. Introduction

Mobile money is widely used for sending, receiving, and storing money. Customers use it for personal payments, business transactions, school fees, bills, and family support. Because mobile money transactions involve financial records, the system that processes them must validate input, update balances correctly, calculate charges, and keep transaction history.

This project uses Java Swing to provide a graphical desktop interface. Java classes are used to model real-world mobile money objects such as customers, agents, wallets, and transactions. The project demonstrates Object Oriented Programming concepts in a financial transaction system.

---

## 3. Problem Statement

Manual mobile money transaction recording can cause several problems:

- Incorrect customer wallet balances.
- Missing transaction references.
- Difficulty finding customer wallets quickly.
- Failure to calculate transaction fees correctly.
- Poor tracking of deposits, withdrawals, and transfers.
- Lack of clear receipts for customers.

The Mobile Money Transaction System solves these problems by validating customer and transaction details, updating balances automatically, calculating fees, storing transaction history, and generating receipts.

---

## 4. Aim and Objectives

### Aim

The aim of this project is to design and implement a Mobile Money Transaction System using Java Swing and Object Oriented Programming.

### Objectives

The objectives are to:

1. Provide cashier login validation.
2. Register mobile money customer wallets.
3. Search customer wallets by name, phone, Ghana ID, or network.
4. Process deposit transactions.
5. Process withdrawal transactions with fees.
6. Process wallet-to-wallet transfers with fees.
7. Update wallet balances automatically.
8. Keep transaction history.
9. Generate and save transaction receipts.
10. Demonstrate encapsulation, inheritance, polymorphism, and abstraction.

---

## 5. Scope of the System

The system covers:

- Cashier authentication.
- Customer wallet registration.
- Customer wallet removal.
- Deposit transactions.
- Withdrawal transactions.
- Transfer transactions.
- Fee calculation.
- Balance update.
- Transaction history.
- Receipt generation.

The system uses in-memory storage. Records are available while the program is running. A future version can add database storage.

---

## 6. System Requirements

### Hardware Requirements

- Computer capable of running Java.
- At least 2 GB RAM.
- Keyboard and mouse.

### Software Requirements

- Java Development Kit 17 or later.
- Windows operating system.
- PowerShell or Command Prompt.
- Git, if uploading to GitHub.

### Development Tools

- Java programming language.
- Java Swing GUI toolkit.
- Batch scripts for running and testing.

---

## 7. System Design

### 7.1 Package Structure

```text
src/com/mobilemoney/system/
  Main.java
  TestHarness.java
  exception/
  formatter/
  gui/
  model/
  service/
```

### 7.2 Main Packages

| Package | Purpose |
|---|---|
| `model` | Contains customers, agents, wallets, providers, and transaction classes. |
| `service` | Contains login, customer repository, fee, and transaction logic. |
| `formatter` | Contains receipt formatting. |
| `gui` | Contains the Java Swing interface and theme. |
| `exception` | Contains the custom validation exception. |

### 7.3 System Flow

1. Cashier opens the application.
2. Cashier logs in with username and PIN.
3. Cashier registers or selects a customer wallet.
4. Cashier chooses Deposit, Withdrawal, or Transfer.
5. The system validates amount and receiver wallet where needed.
6. The system calculates fees and updates balances.
7. The transaction is added to history.
8. The system displays a receipt.

---

## 8. Description of Classes and Methods

| Class | Description |
|---|---|
| `Main` | Starts the Swing application. |
| `TestHarness` | Tests transaction logic without opening the GUI. |
| `Person` | Abstract parent class for common person details. |
| `Customer` | Represents a mobile money wallet customer. |
| `Agent` | Represents a mobile money agent. |
| `Wallet` | Stores network provider, wallet ID, balance, and active status. |
| `NetworkProvider` | Enum for MTN, Telecel, and AirtelTigo providers. |
| `Transaction` | Abstract parent class for all transaction types. |
| `DepositTransaction` | Represents a deposit. |
| `WithdrawalTransaction` | Represents a withdrawal with fee. |
| `TransferTransaction` | Represents a transfer from one wallet to another. |
| `TransactionStatus` | Enum for transaction status. |
| `CustomerRepository` | Stores, searches, adds, and removes customers. |
| `FeeService` | Calculates withdrawal and transfer fees. |
| `TransactionService` | Processes deposits, withdrawals, and transfers. |
| `AuthService` | Validates cashier login. |
| `ReceiptFormatter` | Builds wallet summaries and transaction receipts. |
| `MainFrame` | Contains the Swing GUI screens and event handlers. |
| `AppTheme` | Defines colors, fonts, and button styles. |
| `InvalidInputException` | Handles validation errors. |

### Important Methods

| Method | Purpose |
|---|---|
| `login()` | Checks cashier username and PIN. |
| `add()` | Adds a new customer wallet. |
| `findByPhone()` | Finds a wallet by phone number. |
| `deposit()` | Adds money to a wallet. |
| `withdraw()` | Deducts amount and withdrawal fee. |
| `transfer()` | Moves money from one wallet to another with fee. |
| `credit()` | Increases wallet balance. |
| `debit()` | Reduces wallet balance after validation. |
| `format()` | Builds a transaction receipt. |

---

## 9. GUI Design Explanation

The interface has a login page and a transaction dashboard. The color theme was changed to purple and teal so this version looks different from the earlier copy.

### Login Page

```text
Username: cashier
PIN: 2026
```

### Customer Wallet Section

This section allows the cashier to add and remove customer wallets. It stores customer ID, full name, phone number, Ghana ID, network provider, and opening balance.

### Transaction Section

This section allows the cashier to process deposits, withdrawals, and transfers. Transfers require a receiver phone number.

### Transaction History Section

The transaction history table shows reference number, transaction type, source phone, recipient phone, amount, fee, and status.

### Receipt Section

The receipt area displays wallet summaries and transaction receipts. The receipt can also be saved to a text file.

---

## 10. OOP Concepts Implemented

### Encapsulation

Class fields are private and accessed through public methods. This protects customer details, wallet balances, and transaction information.

### Inheritance

`Customer` and `Agent` extend the abstract `Person` class. Transaction classes also extend the abstract `Transaction` class.

### Polymorphism

`DepositTransaction`, `WithdrawalTransaction`, and `TransferTransaction` each override `getType()`.

### Abstraction

`Person` and `Transaction` are abstract classes. They define common behavior while allowing subclasses to provide specific details.

### Collections

The system uses lists to store customers and transaction history.

### Exception Handling

`InvalidInputException` handles wrong login details, invalid wallet details, insufficient funds, invalid amounts, and missing receiver wallets.

### Event Handling

Swing action listeners handle login, customer registration, customer removal, searching, transaction processing, and receipt saving.

---

## 11. Testing and Validation

### Test Command

```powershell
.\test.bat
```

### Tested Areas

- Customer seed data.
- Deposit transaction.
- Transfer transaction.
- Fee deduction.
- Sender balance update.
- Receiver balance update.
- Transaction history count.

### Sample Test Output

```text
Deposit Ref: MMT17848941890281001
Transfer Ref: MMT17848941891481002
Sender Balance: GHS 784.50
Receiver Balance: GHS 310.25
History Count: 2
```

### Validation Rules

- Username and PIN must be correct.
- Customer name and phone number cannot be blank.
- Opening balance cannot be negative.
- Deposit amount must be greater than zero.
- Withdrawal amount must be greater than zero.
- Transfer receiver must exist.
- Wallet must have enough balance before withdrawal or transfer.

---

## 12. Challenges and Solutions

| Challenge | Solution |
|---|---|
| Avoiding wrong wallet balances | Wallet balance is updated through `credit()` and `debit()` methods. |
| Preventing insufficient-fund transactions | Debit operations validate the available balance. |
| Separating transaction types | Deposit, withdrawal, and transfer have separate subclasses. |
| Keeping the interface simple | Customer, transaction, history, and receipt sections are grouped clearly. |
| Making this variant different | Seed customer names, wallet numbers, colors, README, and report were changed. |

---

## 13. Conclusion

The Mobile Money Transaction System demonstrates how Object Oriented Programming can be used to simulate financial wallet transactions. It allows a cashier to register customers, process deposits, withdrawals, and transfers, calculate fees, update balances, keep transaction history, and generate receipts.

The project demonstrates encapsulation, inheritance, polymorphism, abstraction, exception handling, collections, control structures, methods, and event-driven programming.

---

## 14. Recommendations

Future improvements may include:

1. Database storage for permanent records.
2. Customer PIN verification.
3. Administrator and cashier roles.
4. PDF receipt export.
5. SMS receipt notifications.
6. Daily transaction summaries.
7. Audit trail for transaction reversals.

---

## 15. References

1. Oracle. Java Platform Standard Edition Documentation.
2. Oracle. Java Swing Documentation.
3. INF811D Object Oriented Programming course materials.
4. Project source code: Mobile Money Transaction System.
