# OOP Mapping - Mobile Money Transaction System

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields in `Person`, `Customer`, `Wallet`, and `Transaction`. |
| Inheritance | `Customer` and `Agent` inherit from abstract `Person`. |
| Polymorphism | `DepositTransaction`, `WithdrawalTransaction`, and `TransferTransaction` override `getType()`. |
| Abstraction | `Person` and `Transaction` are abstract classes. |
| Exception handling | `InvalidInputException` validates login, customers, wallet balance, and transaction amounts. |
| Collections | `CustomerRepository` stores customers and `TransactionService` stores transaction history. |
| Event handling | Swing listeners process login, wallet creation, transactions, search, and receipt saving. |
| Modularisation | Code is separated into `model`, `service`, `formatter`, `exception`, and `gui` packages. |
