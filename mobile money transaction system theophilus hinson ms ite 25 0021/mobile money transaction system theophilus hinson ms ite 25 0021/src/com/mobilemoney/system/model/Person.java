package com.mobilemoney.system.model;

import com.mobilemoney.system.exception.InvalidInputException;

public abstract class Person {
    private final String id;
    private String fullName;
    private String phoneNumber;

    protected Person(String id, String fullName, String phoneNumber) throws InvalidInputException {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("ID cannot be blank.");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name cannot be blank.");
        }
        if (phoneNumber == null || phoneNumber.trim().length() < 10) {
            throw new InvalidInputException("Phone number must be at least 10 digits.");
        }
        this.id = id.trim().toUpperCase();
        this.fullName = fullName.trim();
        this.phoneNumber = phoneNumber.trim();
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) throws InvalidInputException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name cannot be blank.");
        }
        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) throws InvalidInputException {
        if (phoneNumber == null || phoneNumber.trim().length() < 10) {
            throw new InvalidInputException("Phone number must be at least 10 digits.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    public abstract String getRole();
}
