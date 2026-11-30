import java.util.Scanner;

public class ATM {

    private Customer customer;
    private Scanner scanner;

    public ATM(Customer customer) {
        this.customer = customer;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        System.out.println("===== ATM SYSTEM =====");

        while (true) {

            System.out.println("\n1. Display Accounts");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    customer.displayAccounts();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    checkBalance();
                    break;

                case 5:
                    calculateInterest();
                    break;

                case 6:
                    transactionHistory();
                    break;

                case 7:
                    System.out.println("Thank you for using the ATM.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private Account getAccount() {

        scanner.nextLine();

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        Account account = customer.getAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        }

        return account;
    }

    private boolean verifyPIN(Account account) {

        System.out.print("Enter PIN: ");
        int pin = scanner.nextInt();

        try {
            account.verifyPIN(pin);
            return true;

        } catch (InvalidPINException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    private void deposit() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        if (!verifyPIN(account)) {
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();

        try {
            account.deposit(amount);
            System.out.println("Deposit successful.");
            System.out.println(
                "Current Balance: " +
                String.format("%.2f", account.getBalance())
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void withdraw() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        if (!verifyPIN(account)) {
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();

        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful.");
            System.out.println(
                "Current Balance: " +
                String.format("%.2f", account.getBalance())
            );

        } catch (InsufficientFundsException |
                 IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    private void checkBalance() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        if (!verifyPIN(account)) {
            return;
        }

        System.out.println(
            "Current Balance: " +
            String.format("%.2f", account.getBalance())
        );
    }

    private void calculateInterest() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        if (!verifyPIN(account)) {
            return;
        }

        double interest = account.calculateInterest();

        System.out.println(
            "Calculated Interest: " +
            String.format("%.2f", interest)
        );
    }

    private void transactionHistory() {

        Account account = getAccount();

        if (account == null) {
            return;
        }

        if (!verifyPIN(account)) {
            return;
        }

        account.displayTransactionLog();
    }

    public static void main(String[] args) {

        Customer customer =
            new Customer(101, "Sivanesh");

        SavingsAccount savings =
            new SavingsAccount(
                "S1001",
                10000.00,
                1234,
                0.04
            );

        CheckingAccount checking =
            new CheckingAccount(
                "C1001",
                5000.00,
                5678,
                2000.00
            );

        customer.addAccount(savings);
        customer.addAccount(checking);

        ATM atm = new ATM(customer);

        atm.start();
    }
}