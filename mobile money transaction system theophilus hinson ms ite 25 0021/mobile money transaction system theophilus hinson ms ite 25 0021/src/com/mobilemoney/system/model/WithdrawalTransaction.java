package com.mobilemoney.system.model;

public class WithdrawalTransaction extends Transaction {
    public WithdrawalTransaction(String reference, String sourcePhone, double amount, double fee,
                                 TransactionStatus status, String note) {
        super(reference, sourcePhone, "AGENT", amount, fee, status, note);
    }

    @Override
    public String getType() {
        return "Withdrawal";
    }
}
