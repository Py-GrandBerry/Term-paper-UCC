package com.mobilemoney.system.service;

public class FeeService {
    public double transferFee(double amount) {
        if (amount <= 0) {
            return 0.0;
        }
        double fee = amount * 0.01;
        if (fee < 0.20) {
            return 0.20;
        }
        if (fee > 10.00) {
            return 10.00;
        }
        return round(fee);
    }

    public double withdrawalFee(double amount) {
        if (amount <= 0) {
            return 0.0;
        }
        double fee = amount * 0.005;
        if (fee < 0.10) {
            return 0.10;
        }
        if (fee > 5.00) {
            return 5.00;
        }
        return round(fee);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
