package com.paytabs.banking_system.model;

public class TransactionResponse {

    private boolean success;
    private String message;
    private double balance;

    public TransactionResponse(boolean success,
                               String message,
                               double balance) {
        this.success = success;
        this.message = message;
        this.balance = balance;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public double getBalance() {
        return balance;
    }
}