package com.securebank.services;

import com.securebank.models.User;
import java.util.List;
import java.util.Scanner;

public class AuthService {
    private static Scanner scanner = new Scanner(System.in);
    private List<User> users;
    private User currentUser;

    public AuthService() {
        this.users = FileService.loadUsers();
    }

    public void register() {
        System.out.println("\n=== REGISTER NEW ACCOUNT ===");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        // Check if username already exists
        if (users.stream().anyMatch(u -> u.getUsername().equals(username))) {
            System.out.println("Username already exists!");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Generate account number
        String accountNumber = "ACC" + System.currentTimeMillis();

        User newUser = new User(username, password, accountNumber);
        users.add(newUser);
        FileService.saveUsers(users);

        System.out.println("Account created successfully!");
        System.out.println("Your account number: " + accountNumber);
    }

    public boolean login() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                System.out.println("Login successful! Welcome, " + username);
                return true;
            }
        }

        System.out.println("Invalid username or password!");
        return false;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        currentUser = null;
        System.out.println("Logged out successfully!");
    }
}