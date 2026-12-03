package com.paytabs.banking_system.model;
import java.time.LocalDateTime;
public class TransactionLog {
    private String transactionId;
private String maskedCardNumber;
private String type;
private double amount;
private String status;
private String message;
private LocalDateTime timestamp;

public TransactionLog(String transactionId,
                      String maskedCardNumber,
                      String type,
                      double amount,
                      String status,
                      String message) {

    this.transactionId = transactionId;
    this.maskedCardNumber = maskedCardNumber;
    this.type = type;
    this.amount = amount;
    this.status = status;
    this.message = message;
    this.timestamp = LocalDateTime.now();
}

public String getTransactionId() {
    return transactionId;
}

public String getMaskedCardNumber() {
    return maskedCardNumber;
}

public String getType() {
    return type;
}

public double getAmount() {
    return amount;
}

public String getStatus() {
    return status;
}

public String getMessage() {
    return message;
}

public LocalDateTime getTimestamp() {
    return timestamp;
}
    
}
