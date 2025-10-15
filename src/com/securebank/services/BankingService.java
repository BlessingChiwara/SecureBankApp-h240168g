package com.securebank.services;

import com.securebank.models.User;
import com.securebank.models.Transaction;
import java.util.List;
import java.util.Scanner;

public class BankingService {
    private static Scanner scanner = new Scanner(System.in);
    private List<User> users;
    private User currentUser;

    public BankingService(List<User> users, User currentUser) {
        this.users = users;
        this.currentUser = currentUser;
    }

    public void showBalance() {
        System.out.println("\n=== ACCOUNT BALANCE ===");
        System.out.printf("Account Number: %s\n", currentUser.getAccountNumber());
        System.out.printf("Current Balance: $%.2f\n", currentUser.getBalance());
    }

    public void deposit() {
        System.out.println("\n=== DEPOSIT FUNDS ===");
        System.out.print("Enter amount to deposit: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }

            double newBalance = currentUser.getBalance() + amount;
            currentUser.setBalance(newBalance);

            // Save transaction
            Transaction transaction = new Transaction(currentUser.getAccountNumber(), "DEPOSIT", amount, newBalance);
            FileService.saveTransaction(transaction);

            // Update users file
            FileService.saveUsers(users);

            System.out.printf("Successfully deposited $%.2f\n", amount);
            System.out.printf("New balance: $%.2f\n", newBalance);

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
        }
    }

    public void withdraw() {
        System.out.println("\n=== WITHDRAW FUNDS ===");
        System.out.print("Enter amount to withdraw: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }

            if (amount > currentUser.getBalance()) {
                System.out.println("Insufficient funds!");
                return;
            }

            double newBalance = currentUser.getBalance() - amount;
            currentUser.setBalance(newBalance);

            // Save transaction
            Transaction transaction = new Transaction(currentUser.getAccountNumber(), "WITHDRAWAL", amount, newBalance);
            FileService.saveTransaction(transaction);

            // Update users file
            FileService.saveUsers(users);

            System.out.printf("Successfully withdrew $%.2f\n", amount);
            System.out.printf("New balance: $%.2f\n", newBalance);

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
        }
    }

    public void showTransactionHistory() {
        System.out.println("\n=== TRANSACTION HISTORY ===");
        List<Transaction> transactions = FileService.loadTransactions(currentUser.getAccountNumber());

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.printf("%-20s %-10s %-10s %-10s\n", "Date", "Type", "Amount", "Balance");
        System.out.println("------------------------------------------------------------");

        for (Transaction transaction : transactions) {
            System.out.printf("%-20s %-10s $%-9.2f $%-9.2f\n",
                    transaction.getTimestamp().toString(),
                    transaction.getType(),
                    transaction.getAmount(),
                    transaction.getBalanceAfter());
        }
    }
}