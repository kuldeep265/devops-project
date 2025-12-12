package bank.service;

import bank.model.User;

import java.util.List;
import java.util.Scanner;

public class AuthenticationService {
    private FileManager fileManager;
    private List<User> users;
    
    public AuthenticationService(FileManager fileManager) {
        this.fileManager = fileManager;
        this.users = fileManager.loadUsers();
    }
    
    public User signUp(Scanner scanner) {
        System.out.println("\n========== SIGN UP ==========");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        // Check if username already exists
        if (findUserByUsername(username) != null) {
            System.out.println("Username already exists! Please choose another one.");
            return null;
        }
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine().trim();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine().trim();
        
        // Validate inputs
        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty() || email.isEmpty() || phoneNumber.isEmpty()) {
            System.out.println("All fields are required! Please try again.");
            return null;
        }
        
        User newUser = new User(username, password, fullName, email, phoneNumber);
        users.add(newUser);
        fileManager.saveUsers(users);
        
        System.out.println("\n✓ Account created successfully!");
        System.out.println("Your Account Number: " + newUser.getAccountNumber());
        System.out.println("Please sign in to continue.\n");
        
        return newUser;
    }
    
    public User signIn(Scanner scanner) {
        System.out.println("\n========== SIGN IN ==========");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        User user = findUserByUsername(username);
        
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("\n✓ Sign in successful! Welcome, " + user.getFullName() + "!\n");
            return user;
        } else {
            System.out.println("\n✗ Invalid username or password! Please try again.\n");
            return null;
        }
    }
    
    public User findUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public User findUserByAccountNumber(String accountNumber) {
        for (User user : users) {
            if (user.getAccountNumber().equals(accountNumber)) {
                return user;
            }
        }
        return null;
    }
    
    public void updateUser(User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(updatedUser.getUsername())) {
                users.set(i, updatedUser);
                fileManager.saveUsers(users);
                break;
            }
        }
    }
    
    public void refreshUsers() {
        this.users = fileManager.loadUsers();
    }
}



