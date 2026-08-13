package com.mobilemoney.system.model;

public class TransferTransaction extends Transaction {
    public TransferTransaction(String reference, String sourcePhone, String destinationPhone, double amount,
                               double fee, TransactionStatus status, String note) {
        super(reference, sourcePhone, destinationPhone, amount, fee, status, note);
    }

    @Override
    public String getType() {
        return "Transfer";
    }
}
