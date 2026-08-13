package com.mobilemoney.system.service;

import com.mobilemoney.system.exception.InvalidInputException;
import com.mobilemoney.system.model.Customer;
import com.mobilemoney.system.model.DepositTransaction;
import com.mobilemoney.system.model.Transaction;
import com.mobilemoney.system.model.TransactionStatus;
import com.mobilemoney.system.model.TransferTransaction;
import com.mobilemoney.system.model.WithdrawalTransaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class TransactionService {
    private final FeeService feeService = new FeeService();
    private final List<Transaction> history = new ArrayList<>();
    private final AtomicInteger counter = new AtomicInteger(1000);

    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public Transaction deposit(Customer customer, double amount, String note) throws InvalidInputException {
        requireCustomer(customer);
        validateAmount(amount);
        customer.getWallet().credit(amount);
        Transaction transaction = new DepositTransaction(nextReference(), customer.getPhoneNumber(), amount,
                TransactionStatus.SUCCESSFUL, note);
        history.add(transaction);
        return transaction;
    }

    public Transaction withdraw(Customer customer, double amount, String note) throws InvalidInputException {
        requireCustomer(customer);
        validateAmount(amount);
        double fee = feeService.withdrawalFee(amount);
        customer.getWallet().debit(amount + fee);
        Transaction transaction = new WithdrawalTransaction(nextReference(), customer.getPhoneNumber(), amount, fee,
                TransactionStatus.SUCCESSFUL, note);
        history.add(transaction);
        return transaction;
    }

    public Transaction transfer(Customer sender, Customer receiver, double amount, String note) throws InvalidInputException {
        requireCustomer(sender);
        requireCustomer(receiver);
        if (sender.getPhoneNumber().equals(receiver.getPhoneNumber())) {
            throw new InvalidInputException("Sender and receiver cannot be the same wallet.");
        }
        validateAmount(amount);
        double fee = feeService.transferFee(amount);
        sender.getWallet().debit(amount + fee);
        receiver.getWallet().credit(amount);
        Transaction transaction = new TransferTransaction(nextReference(), sender.getPhoneNumber(), receiver.getPhoneNumber(),
                amount, fee, TransactionStatus.SUCCESSFUL, note);
        history.add(transaction);
        return transaction;
    }

    private void requireCustomer(Customer customer) throws InvalidInputException {
        if (customer == null) {
            throw new InvalidInputException("Select a customer wallet first.");
        }
    }

    private void validateAmount(double amount) throws InvalidInputException {
        if (amount <= 0) {
            throw new InvalidInputException("Amount must be greater than zero.");
        }
    }

    private String nextReference() {
        return "MMT" + System.currentTimeMillis() + counter.incrementAndGet();
    }
}
