# Mobile Money Transaction System

Java Swing desktop application for registering mobile money customers and processing deposits, withdrawals, transfers, transaction fees, wallet balances, transaction history, and receipts.

## Student Details

- Name: Theophilus Hinson
- Registration Number: MS/ITE/25/0021
- Course: INF811D Object Oriented Programming
- Topic: Mobile Money Transaction System

## Login

```text
Username: cashier
PIN: 2026
```

## Features

- Cashier login validation.
- Add and remove customer wallets.
- Track customer name, phone, Ghana ID, network, and balance.
- Process deposits.
- Process withdrawals with fee calculation.
- Process wallet-to-wallet transfers with fee calculation.
- Validate insufficient funds and missing receiver wallets.
- Show transaction history.
- Generate and save transaction receipts.

## Run

```powershell
cd "C:\Users\Administrator\Desktop\msc oops Projects\mobile money transaction system theophilus hinson ms ite 25 0021"
.\run.bat
```

## Test

```powershell
cd "C:\Users\Administrator\Desktop\msc oops Projects\mobile money transaction system theophilus hinson ms ite 25 0021"
.\test.bat
```

## OOP Concepts

- Encapsulation: private fields and public methods in customer, wallet, and transaction classes.
- Inheritance: `Customer` and `Agent` extend abstract `Person`.
- Polymorphism: transaction subclasses override `getType()`.
- Abstraction: abstract `Person` and abstract `Transaction`.
- Exception handling: `InvalidInputException` for validation.
- Collections: transaction history and customer repository use lists.
- Event handling: Swing buttons and search field listeners.

