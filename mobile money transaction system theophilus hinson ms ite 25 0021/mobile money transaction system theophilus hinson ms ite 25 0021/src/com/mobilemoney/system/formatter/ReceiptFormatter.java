package com.mobilemoney.system.formatter;

import com.mobilemoney.system.model.Customer;
import com.mobilemoney.system.model.Transaction;

public class ReceiptFormatter {
    public String format(Transaction transaction, Customer selectedCustomer) {
        if (transaction == null) {
            if (selectedCustomer == null) {
                return "Select a wallet or run a transaction to view details.";
            }
            return walletSummary(selectedCustomer);
        }

        StringBuilder builder = new StringBuilder();
        builder.append("MOBILE MONEY TRANSACTION RECEIPT\n\n");
        builder.append("Reference : ").append(transaction.getReference()).append("\n");
        builder.append("Date/Time : ").append(transaction.getFormattedDate()).append("\n");
        builder.append("Type      : ").append(transaction.getType()).append("\n");
        builder.append("Source    : ").append(transaction.getSourcePhone()).append("\n");
        builder.append("Recipient : ").append(transaction.getDestinationPhone()).append("\n");
        builder.append(String.format("Amount    : GHS %.2f%n", transaction.getAmount()));
        builder.append(String.format("Fee       : GHS %.2f%n", transaction.getFee()));
        builder.append("Status    : ").append(transaction.getStatus()).append("\n");
        if (!transaction.getNote().isEmpty()) {
            builder.append("Note      : ").append(transaction.getNote()).append("\n");
        }
        if (selectedCustomer != null) {
            builder.append("\nSelected Wallet Balance\n");
            builder.append(selectedCustomer.getFullName()).append(" - ").append(selectedCustomer.getPhoneNumber()).append("\n");
            builder.append(String.format("Balance: GHS %.2f%n", selectedCustomer.getWallet().getBalance()));
        }
        return builder.toString();
    }

    public String walletSummary(Customer customer) {
        StringBuilder builder = new StringBuilder();
        builder.append("WALLET SUMMARY\n\n");
        builder.append("Customer : ").append(customer.getFullName()).append("\n");
        builder.append("Phone    : ").append(customer.getPhoneNumber()).append("\n");
        builder.append("Network  : ").append(customer.getWallet().getNetworkProvider().getLabel()).append("\n");
        builder.append("Ghana ID : ").append(customer.getNationalId()).append("\n");
        builder.append("Wallet ID: ").append(customer.getWallet().getWalletId()).append("\n");
        builder.append(String.format("Balance  : GHS %.2f%n", customer.getWallet().getBalance()));
        builder.append("Status   : ").append(customer.getWallet().isActive() ? "Active" : "Inactive").append("\n");
        return builder.toString();
    }
}
