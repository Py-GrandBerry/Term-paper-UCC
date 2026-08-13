package com.mobilemoney.system;

import com.mobilemoney.system.exception.InvalidInputException;
import com.mobilemoney.system.model.Customer;
import com.mobilemoney.system.model.Transaction;
import com.mobilemoney.system.service.CustomerRepository;
import com.mobilemoney.system.service.TransactionService;

public class TestHarness {
    public static void main(String[] args) throws InvalidInputException {
        CustomerRepository repository = new CustomerRepository();
        TransactionService transactionService = new TransactionService();
        Customer sender = repository.findByPhone("0247102030").orElseThrow();
        Customer receiver = repository.findByPhone("0208405060").orElseThrow();

        Transaction deposit = transactionService.deposit(sender, 100.00, "Test deposit");
        Transaction transfer = transactionService.transfer(sender, receiver, 50.00, "Test transfer");

        System.out.println("Deposit Ref: " + deposit.getReference());
        System.out.println("Transfer Ref: " + transfer.getReference());
        System.out.printf("Sender Balance: GHS %.2f%n", sender.getWallet().getBalance());
        System.out.printf("Receiver Balance: GHS %.2f%n", receiver.getWallet().getBalance());
        System.out.println("History Count: " + transactionService.getHistory().size());
    }
}
