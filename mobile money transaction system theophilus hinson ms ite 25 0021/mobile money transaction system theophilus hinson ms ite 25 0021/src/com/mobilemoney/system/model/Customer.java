package com.mobilemoney.system.model;

import com.mobilemoney.system.exception.InvalidInputException;

public class Customer extends Person {
    private String nationalId;
    private final Wallet wallet;

    public Customer(String id, String fullName, String phoneNumber, String nationalId,
                    NetworkProvider provider, double openingBalance) throws InvalidInputException {
        super(id, fullName, phoneNumber);
        setNationalId(nationalId);
        this.wallet = new Wallet(id + "-WALLET", provider, openingBalance);
    }

    @Override
    public String getRole() {
        return "Mobile Money Customer";
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) throws InvalidInputException {
        if (nationalId == null || nationalId.trim().isEmpty()) {
            throw new InvalidInputException("National ID cannot be blank.");
        }
        this.nationalId = nationalId.trim().toUpperCase();
    }

    public Wallet getWallet() {
        return wallet;
    }

    @Override
    public String toString() {
        return getPhoneNumber() + " - " + getFullName();
    }
}
