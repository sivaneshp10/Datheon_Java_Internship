import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    protected String accountNumber;
    protected double balance;
    protected int pin;
    protected List<Transaction> transactionLog;

    public Account(String accountNumber, double initialBalance, int pin) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.pin = pin;
        this.transactionLog = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void verifyPIN(int enteredPIN) throws InvalidPINException {
        if (enteredPIN != pin) {
            throw new InvalidPINException("Invalid PIN.");
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        balance += amount;

        transactionLog.add(
            new Transaction("DEPOSIT", amount, balance)
        );
    }

    public abstract void withdraw(double amount)
            throws InsufficientFundsException;

    public abstract double calculateInterest();

    public void displayTransactionLog() {

        if (transactionLog.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction : transactionLog) {
            System.out.println(transaction);
        }
    }
}