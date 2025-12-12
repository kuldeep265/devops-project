package bank;

import bank.model.User;
import bank.service.AuthenticationService;
import bank.service.BankService;
import bank.service.FileManager;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static FileManager fileManager;
    private static AuthenticationService authService;
    private static BankService bankService;
    private static User currentUser;
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    WELCOME TO BANK MANAGEMENT SYSTEM  ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        // Initialize services
        fileManager = new FileManager();
        authService = new AuthenticationService(fileManager);
        bankService = new BankService(fileManager, authService);
        
        // Main menu loop
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                showBankMenu();
            }
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Sign In");
        System.out.println("2. Sign Up");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                currentUser = authService.signIn(scanner);
                if (currentUser != null) {
                    authService.refreshUsers();
                }
                break;
            case 2:
                User newUser = authService.signUp(scanner);
                if (newUser != null) {
                    // Optionally auto sign in after sign up
                    System.out.print("Would you like to sign in now? (y/n): ");
                    String response = scanner.nextLine().trim().toLowerCase();
                    if (response.equals("y") || response.equals("yes")) {
                        currentUser = newUser;
                    }
                }
                break;
            case 3:
                System.out.println("\nThank you for using Bank Management System. Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option! Please try again.");
        }
    }
    
    private static void showBankMenu() {
        System.out.println("\n========== BANK MENU ==========");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Transfer Money");
        System.out.println("5. View Transaction History");
        System.out.println("6. View Account Details");
        System.out.println("7. Change Password");
        System.out.println("8. Sign Out");
        System.out.print("Choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                System.out.print("Enter amount to deposit: $");
                double depositAmount = getDoubleInput();
                bankService.deposit(currentUser, depositAmount);
                refreshCurrentUser();
                break;
            case 2:
                System.out.print("Enter amount to withdraw: $");
                double withdrawAmount = getDoubleInput();
                bankService.withdraw(currentUser, withdrawAmount);
                refreshCurrentUser();
                break;
            case 3:
                bankService.checkBalance(currentUser);
                break;
            case 4:
                System.out.print("Enter recipient account number: ");
                String recipientAccount = scanner.nextLine().trim();
                System.out.print("Enter amount to transfer: $");
                double transferAmount = getDoubleInput();
                bankService.transfer(currentUser, recipientAccount, transferAmount);
                refreshCurrentUser();
                break;
            case 5:
                bankService.viewTransactionHistory(currentUser);
                break;
            case 6:
                bankService.viewAccountDetails(currentUser);
                break;
            case 7:
                System.out.print("Enter old password: ");
                String oldPassword = scanner.nextLine().trim();
                System.out.print("Enter new password: ");
                String newPassword = scanner.nextLine().trim();
                if (bankService.changePassword(currentUser, oldPassword, newPassword)) {
                    refreshCurrentUser();
                }
                break;
            case 8:
                System.out.println("\n✓ Signed out successfully!");
                currentUser = null;
                break;
            default:
                System.out.println("Invalid option! Please try again.");
        }
    }
    
    private static void refreshCurrentUser() {
        authService.refreshUsers();
        currentUser = authService.findUserByUsername(currentUser.getUsername());
        bankService.refreshTransactions();
    }
    
    private static int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

