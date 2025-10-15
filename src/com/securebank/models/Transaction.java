package com.securebank.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction implements Serializable {
    private String accountNumber;
    private String type; // DEPOSIT or WITHDRAWAL
    private double amount;
    private double balanceAfter;
    private LocalDateTime timestamp;

    public Transaction(String accountNumber, String type, double amount, double balanceAfter) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return accountNumber + "," + type + "," + amount + "," + balanceAfter + "," + timestamp.format(formatter);
    }

    public static Transaction fromString(String data) {
        String[] parts = data.split(",");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Transaction transaction = new Transaction(parts[0], parts[1], Double.parseDouble(parts[2]), Double.parseDouble(parts[3]));
        // Note: timestamp reconstruction would need additional handling
        return transaction;
    }
}