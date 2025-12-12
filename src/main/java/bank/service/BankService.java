package bank.service;

import bank.model.User;
import bank.model.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BankService {
    private FileManager fileManager;
    private AuthenticationService authService;
    private List<Transaction> transactions;
    
    public BankService(FileManager fileManager, AuthenticationService authService) {
        this.fileManager = fileManager;
        this.authService = authService;
        this.transactions = fileManager.loadTransactions();
    }
    
    public boolean deposit(User user, double amount) {
        if (amount <= 0) {
            System.out.println("✗ Invalid amount! Amount must be greater than 0.");
            return false;
        }
        
        user.setBalance(user.getBalance() + amount);
        authService.updateUser(user);
        
        Transaction transaction = new Transaction(user.getAccountNumber(), "DEPOSIT", amount, "Cash deposit");
        transactions.add(transaction);
        fileManager.saveTransactions(transactions);
        
        System.out.println("✓ Successfully deposited $" + String.format("%.2f", amount));
        System.out.println("Current Balance: $" + String.format("%.2f", user.getBalance()));
        return true;
    }
    
    public boolean withdraw(User user, double amount) {
        if (amount <= 0) {
            System.out.println("✗ Invalid amount! Amount must be greater than 0.");
            return false;
        }
        
        if (user.getBalance() < amount) {
            System.out.println("✗ Insufficient balance! Your current balance is $" + String.format("%.2f", user.getBalance()));
            return false;
        }
        
        user.setBalance(user.getBalance() - amount);
        authService.updateUser(user);
        
        Transaction transaction = new Transaction(user.getAccountNumber(), "WITHDRAWAL", amount, "Cash withdrawal");
        transactions.add(transaction);
        fileManager.saveTransactions(transactions);
        
        System.out.println("✓ Successfully withdrew $" + String.format("%.2f", amount));
        System.out.println("Current Balance: $" + String.format("%.2f", user.getBalance()));
        return true;
    }
    
    public void checkBalance(User user) {
        System.out.println("\n========== ACCOUNT BALANCE ==========");
        System.out.println("Account Number: " + user.getAccountNumber());
        System.out.println("Account Holder: " + user.getFullName());
        System.out.println("Current Balance: $" + String.format("%.2f", user.getBalance()));
        System.out.println("=====================================\n");
    }
    
    public boolean transfer(User sender, String recipientAccountNumber, double amount) {
        if (amount <= 0) {
            System.out.println("✗ Invalid amount! Amount must be greater than 0.");
            return false;
        }
        
        if (sender.getBalance() < amount) {
            System.out.println("✗ Insufficient balance! Your current balance is $" + String.format("%.2f", sender.getBalance()));
            return false;
        }
        
        User recipient = authService.findUserByAccountNumber(recipientAccountNumber);
        if (recipient == null) {
            System.out.println("✗ Recipient account not found!");
            return false;
        }
        
        if (sender.getAccountNumber().equals(recipientAccountNumber)) {
            System.out.println("✗ Cannot transfer to your own account!");
            return false;
        }
        
        // Deduct from sender
        sender.setBalance(sender.getBalance() - amount);
        authService.updateUser(sender);
        
        // Add to recipient
        recipient.setBalance(recipient.getBalance() + amount);
        authService.updateUser(recipient);
        
        // Create transactions
        Transaction senderTransaction = new Transaction(sender.getAccountNumber(), "TRANSFER", amount, 
                "Transfer to " + recipientAccountNumber, recipientAccountNumber);
        Transaction recipientTransaction = new Transaction(recipientAccountNumber, "TRANSFER", amount, 
                "Transfer from " + sender.getAccountNumber(), sender.getAccountNumber());
        
        transactions.add(senderTransaction);
        transactions.add(recipientTransaction);
        fileManager.saveTransactions(transactions);
        
        System.out.println("✓ Successfully transferred $" + String.format("%.2f", amount) + " to account " + recipientAccountNumber);
        System.out.println("Your Current Balance: $" + String.format("%.2f", sender.getBalance()));
        return true;
    }
    
    public void viewTransactionHistory(User user) {
        List<Transaction> userTransactions = transactions.stream()
                .filter(t -> t.getAccountNumber().equals(user.getAccountNumber()))
                .collect(Collectors.toList());
        
        System.out.println("\n========== TRANSACTION HISTORY ==========");
        if (userTransactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction transaction : userTransactions) {
                System.out.println(transaction);
            }
        }
        System.out.println("==========================================\n");
    }
    
    public void viewAccountDetails(User user) {
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number: " + user.getAccountNumber());
        System.out.println("Full Name: " + user.getFullName());
        System.out.println("Username: " + user.getUsername());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Phone Number: " + user.getPhoneNumber());
        System.out.println("Balance: $" + String.format("%.2f", user.getBalance()));
        System.out.println("=====================================\n");
    }
    
    public boolean changePassword(User user, String oldPassword, String newPassword) {
        if (!user.getPassword().equals(oldPassword)) {
            System.out.println("✗ Incorrect old password!");
            return false;
        }
        
        if (newPassword.isEmpty()) {
            System.out.println("✗ New password cannot be empty!");
            return false;
        }
        
        user.setPassword(newPassword);
        authService.updateUser(user);
        System.out.println("✓ Password changed successfully!");
        return true;
    }
    
    public void refreshTransactions() {
        this.transactions = fileManager.loadTransactions();
    }
}



