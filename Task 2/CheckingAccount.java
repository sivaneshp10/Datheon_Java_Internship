public class CheckingAccount extends Account {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double initialBalance,
                           int pin, double overdraftLimit) {

        super(accountNumber, initialBalance, pin);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(
                "Withdrawal exceeds overdraft limit."
            );
        }

        balance -= amount;

        transactionLog.add(
            new Transaction("WITHDRAW", amount, balance)
        );
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }
}
