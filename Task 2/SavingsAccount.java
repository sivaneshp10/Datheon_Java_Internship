public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(String accountNumber, double initialBalance,
                           int pin, double interestRate) {

        super(accountNumber, initialBalance, pin);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds in savings account."
            );
        }

        balance -= amount;

        transactionLog.add(
            new Transaction("WITHDRAW", amount, balance)
        );
    }

    @Override
    public double calculateInterest() {
        return balance * interestRate;
    }
}