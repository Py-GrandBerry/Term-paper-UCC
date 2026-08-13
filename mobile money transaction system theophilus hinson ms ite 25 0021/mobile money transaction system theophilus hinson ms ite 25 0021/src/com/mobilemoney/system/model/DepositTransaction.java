package com.mobilemoney.system.model;

public class DepositTransaction extends Transaction {
    public DepositTransaction(String reference, String destinationPhone, double amount, TransactionStatus status, String note) {
        super(reference, "AGENT", destinationPhone, amount, 0.0, status, note);
    }

    @Override
    public String getType() {
        return "Deposit";
    }
}
