package com.paytabs.banking_system.model;

public class BankCard {
    private String cardHash;
private String pinHash;
private String customerName;
private double balance;

public BankCard(String cardHash, String pinHash,
                String customerName, double balance) {

    this.cardHash = cardHash;
    this.pinHash = pinHash;
    this.customerName = customerName;
    this.balance = balance;
}

public String getCardHash() {
    return cardHash;
}

public String getPinHash() {
    return pinHash;
}

public String getCustomerName() {
    return customerName;
}

public double getBalance() {
    return balance;
}

public void setBalance(double balance) {
    this.balance = balance;
}
}
