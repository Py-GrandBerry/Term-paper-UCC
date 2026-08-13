package com.mobilemoney.system.model;

import com.mobilemoney.system.exception.InvalidInputException;

public class Wallet {
    private final String walletId;
    private final NetworkProvider networkProvider;
    private double balance;
    private boolean active;

    public Wallet(String walletId, NetworkProvider networkProvider, double openingBalance) throws InvalidInputException {
        if (walletId == null || walletId.trim().isEmpty()) {
            throw new InvalidInputException("Wallet ID cannot be blank.");
        }
        if (networkProvider == null) {
            throw new InvalidInputException("Network provider is required.");
        }
        if (openingBalance < 0) {
            throw new InvalidInputException("Opening balance cannot be negative.");
        }
        this.walletId = walletId.trim().toUpperCase();
        this.networkProvider = networkProvider;
        this.balance = openingBalance;
        this.active = true;
    }

    public String getWalletId() {
        return walletId;
    }

    public NetworkProvider getNetworkProvider() {
        return networkProvider;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void credit(double amount) throws InvalidInputException {
        if (!active) {
            throw new InvalidInputException("Wallet is inactive.");
        }
        if (amount <= 0) {
            throw new InvalidInputException("Credit amount must be greater than zero.");
        }
        balance += amount;
    }

    public void debit(double amount) throws InvalidInputException {
        if (!active) {
            throw new InvalidInputException("Wallet is inactive.");
        }
        if (amount <= 0) {
            throw new InvalidInputException("Debit amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InvalidInputException("Insufficient wallet balance.");
        }
        balance -= amount;
    }
}
