package com.mobilemoney.system.model;

import com.mobilemoney.system.exception.InvalidInputException;

public class Agent extends Person {
    private final String branchName;

    public Agent(String id, String fullName, String phoneNumber, String branchName) throws InvalidInputException {
        super(id, fullName, phoneNumber);
        if (branchName == null || branchName.trim().isEmpty()) {
            throw new InvalidInputException("Branch name cannot be blank.");
        }
        this.branchName = branchName.trim();
    }

    @Override
    public String getRole() {
        return "Mobile Money Agent";
    }

    public String getBranchName() {
        return branchName;
    }
}
