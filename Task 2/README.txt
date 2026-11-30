TASK 2 - CORE BANKING ENGINE

Project Description:
A Java-based core banking engine that models customer bank accounts.
The system supports Savings Accounts and Checking Accounts with
secure PIN verification, deposits, withdrawals, interest calculation,
overdraft limits, and transaction history.

Features:
1. Savings Account
2. Checking Account
3. Customer Account Management
4. PIN Verification
5. Deposit
6. Withdrawal
7. Interest Calculation
8. Overdraft Limit
9. Custom Exception Handling
10. Transaction Logging with Timestamp
11. ATM Menu System

Java Concepts Used:
- Object-Oriented Programming
- Abstract Classes
- Inheritance
- Polymorphism
- Encapsulation
- Exception Handling
- Custom Exceptions
- ArrayList
- LocalDateTime
- Scanner

Custom Exceptions:
- InvalidPINException
- InsufficientFundsException

Files:
- Account.java
- SavingsAccount.java
- CheckingAccount.java
- Customer.java
- ATM.java
- Transaction.java
- InvalidPINException.java
- InsufficientFundsException.java

How to Run:

1. Open terminal in the Task 2 folder.
2. Compile all Java files:

javac *.java

3. Run the ATM:

java ATM

Sample Accounts:

Savings Account:
Account Number: S1001
Initial Balance: 10000.00
PIN: 1234
Interest Rate: 4%

Checking Account:
Account Number: C1001
Initial Balance: 5000.00
PIN: 5678
Overdraft Limit: 2000.00

Testing Completed:
- Deposit successful
- Withdrawal successful
- Invalid PIN handled
- Insufficient funds handled
- Interest calculated
- Transaction history displayed
- Checking account overdraft tested
- Overdraft limit validated