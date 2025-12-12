# Bank Management System

A comprehensive Java-based Bank Management System with full banking functionality including user authentication, account management, transactions, and more.

## Features

### Authentication
- **Sign Up**: Create a new bank account with username, password, full name, email, and phone number
- **Sign In**: Secure login with username and password
- **Change Password**: Update your account password

### Banking Operations
- **Deposit Money**: Add funds to your account
- **Withdraw Money**: Withdraw funds from your account (with balance validation)
- **Check Balance**: View your current account balance
- **Transfer Money**: Transfer funds to other accounts
- **Transaction History**: View all your past transactions
- **Account Details**: View complete account information

## Project Structure

```
int331-project/
├── src/
│   └── main/
│       └── java/
│           └── bank/
│               ├── Main.java                    # Main entry point
│               ├── model/
│               │   ├── User.java                # User/Account model
│               │   └── Transaction.java         # Transaction model
│               └── service/
│                   ├── AuthenticationService.java  # Handles sign in/sign up
│                   ├── BankService.java         # Core banking operations
│                   └── FileManager.java         # Data persistence
├── data/                                        # Data storage directory (auto-created)
│   ├── users.dat                               # User data file
│   └── transactions.dat                        # Transaction data file
└── README.md
```

## How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Command line/terminal access

### Compilation and Execution

1. **Compile the project:**
   ```bash
   javac -d bin src/main/java/bank/**/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp bin bank.Main
   ```

   Or if you're in the project root:
   ```bash
   java -cp bin bank.Main
   ```

### Alternative: Using IDE
1. Open the project in your Java IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)
2. Set the source folder to `src/main/java`
3. Run the `Main.java` file

## Usage Guide

### First Time Setup
1. Run the application
2. Select option **2** to Sign Up
3. Fill in all required details:
   - Username (must be unique)
   - Password
   - Full Name
   - Email
   - Phone Number
4. Your account number will be automatically generated
5. Sign in with your credentials

### Banking Operations
After signing in, you can:
- **Deposit**: Add money to your account
- **Withdraw**: Remove money (if sufficient balance)
- **Transfer**: Send money to other accounts (need recipient account number)
- **View History**: See all your transactions
- **Check Balance**: View current account balance
- **Account Details**: View your complete profile

## Data Storage

The system uses file-based persistence:
- User data is stored in `data/users.dat`
- Transaction data is stored in `data/transactions.dat`
- The `data/` directory is automatically created on first run

## Security Notes

⚠️ **Important**: This is a demonstration project. For production use, consider:
- Password encryption/hashing
- Secure file storage
- Database instead of file storage
- Additional security measures

## Example Workflow

1. **Sign Up** → Create account with username "john_doe"
2. **Sign In** → Login with credentials
3. **Deposit** → Add $1000 to account
4. **Check Balance** → Verify $1000 balance
5. **Withdraw** → Withdraw $200
6. **Transfer** → Send $300 to another account
7. **View History** → See all transactions
8. **Sign Out** → Logout

## Features in Detail

- **Account Number Generation**: Automatically generated unique account numbers
- **Balance Validation**: Prevents overdrafts
- **Transaction Tracking**: All operations are logged with timestamps
- **Data Persistence**: All data is saved to files automatically
- **User-Friendly Interface**: Clean console-based menu system

## Troubleshooting

- **Compilation Errors**: Ensure Java JDK is properly installed and PATH is set
- **File Errors**: Ensure you have write permissions in the project directory
- **Class Not Found**: Make sure you're running from the correct directory with proper classpath

## Future Enhancements

Potential improvements:
- Database integration (MySQL, PostgreSQL)
- Web interface
- Multiple account types
- Interest calculation
- Loan management
- Reports and analytics
- Email notifications

---

**Developed with Java** ☕

