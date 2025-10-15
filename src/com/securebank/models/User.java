package com.securebank.models;

import java.io.Serializable;

public class User implements Serializable {
    private String username;
    private String password; // In real app, this would be hashed
    private String accountNumber;
    private double balance;

    public User(String username, String password, String accountNumber) {
        this.username = username;
        this.password = password;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    // Getters and Setters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return username + "," + password + "," + accountNumber + "," + balance;
    }

    public static User fromString(String data) {
        String[] parts = data.split(",");
        User user = new User(parts[0], parts[1], parts[2]);
        user.setBalance(Double.parseDouble(parts[3]));
        return user;
    }
}