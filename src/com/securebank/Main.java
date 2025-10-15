package com.securebank;

import com.securebank.services.AuthService;
import com.securebank.services.BankingService;
import com.securebank.services.FileService;
import com.securebank.models.User;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthService authService = new AuthService();

    public static void main(String[] args) {
        System.out.println("=== WELCOME TO SECURE BANKING APPLICATION ===");

        while (true) {
            if (authService.getCurrentUser() == null) {
                showMainMenu();
            } else {
                showBankingMenu();
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                authService.login();
                break;
            case "2":
                authService.register();
                break;
            case "3":
                System.out.println("Thank you for using Secure Banking Application!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option! Please try again.");
        }
    }

    private static void showBankingMenu() {
        User currentUser = authService.getCurrentUser();
        BankingService bankingService = new BankingService(FileService.loadUsers(), currentUser);

        System.out.println("\n=== BANKING MENU ===");
        System.out.println("1. View Balance");
        System.out.println("2. Deposit Funds");
        System.out.println("3. Withdraw Funds");
        System.out.println("4. Transaction History");
        System.out.println("5. Logout");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                bankingService.showBalance();
                break;
            case "2":
                bankingService.deposit();
                break;
            case "3":
                bankingService.withdraw();
                break;
            case "4":
                bankingService.showTransactionHistory();
                break;
            case "5":
                authService.logout();
                break;
            default:
                System.out.println("Invalid option! Please try again.");
        }
    }
}