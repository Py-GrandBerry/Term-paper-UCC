package com.mobilemoney.system.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Transaction {
    private final String reference;
    private final LocalDateTime createdAt;
    private final String sourcePhone;
    private final String destinationPhone;
    private final double amount;
    private final double fee;
    private final TransactionStatus status;
    private final String note;

    protected Transaction(String reference, String sourcePhone, String destinationPhone, double amount,
                          double fee, TransactionStatus status, String note) {
        this.reference = reference;
        this.createdAt = LocalDateTime.now();
        this.sourcePhone = sourcePhone;
        this.destinationPhone = destinationPhone;
        this.amount = amount;
        this.fee = fee;
        this.status = status;
        this.note = note == null ? "" : note.trim();
    }

    public String getReference() {
        return reference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getFormattedDate() {
        return createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getSourcePhone() {
        return sourcePhone;
    }

    public String getDestinationPhone() {
        return destinationPhone;
    }

    public double getAmount() {
        return amount;
    }

    public double getFee() {
        return fee;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public abstract String getType();
}
