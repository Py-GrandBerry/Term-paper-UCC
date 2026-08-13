package com.mobilemoney.system.model;

public enum NetworkProvider {
    MTN("MTN Mobile Money"),
    TELECEL("Telecel Cash"),
    AIRTELTIGO("AirtelTigo Money");

    private final String label;

    NetworkProvider(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
