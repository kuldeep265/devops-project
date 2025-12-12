# Quick Start Guide

## Running the Bank Management System

### Method 1: Using Batch Files (Windows - Easiest)

1. **Compile the project:**
   - Double-click `compile.bat` or run it from command prompt
   - This will create the `bin` folder with compiled classes

2. **Run the application:**
   - Double-click `run.bat` or run it from command prompt
   - The application will start

### Method 2: Using Command Line

1. **Compile:**
   ```bash
   javac -d bin -encoding UTF-8 src\main\java\bank\*.java src\main\java\bank\model\*.java src\main\java\bank\service\*.java
   ```

2. **Run:**
   ```bash
   java -cp bin bank.Main
   ```

## First Steps

1. **Sign Up** (Option 2):
   - Create a new account
   - Fill in all details
   - Note your account number

2. **Sign In** (Option 1):
   - Use your username and password

3. **Start Banking:**
   - Deposit money
   - Withdraw money
   - Transfer funds
   - View transactions

## Sample Test Flow

1. Sign Up with:
   - Username: `testuser`
   - Password: `password123`
   - Name: `John Doe`
   - Email: `john@example.com`
   - Phone: `1234567890`

2. Sign In with your credentials

3. Deposit $1000

4. Check Balance (should show $1000)

5. Withdraw $200

6. Check Balance (should show $800)

7. View Transaction History

8. Sign Out

Enjoy using the Bank Management System!



