import java.util.ArrayList;
import java.util.List;

public class Customer {

    private int customerId;
    private String name;
    private List<Account> accounts;

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account getAccount(String accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public void displayAccounts() {

        System.out.println("\n===== CUSTOMER DETAILS =====");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);

        System.out.println("\nAccounts:");

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (Account account : accounts) {
            System.out.println(
                "Account Number: " + account.getAccountNumber()
                + " | Balance: "
                + String.format("%.2f", account.getBalance())
            );
        }
    }
}