import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String type;
    private double amount;
    private double resultingBalance;
    private LocalDateTime timestamp;

    public Transaction(String type, double amount, double resultingBalance) {
        this.type = type;
        this.amount = amount;
        this.resultingBalance = resultingBalance;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return timestamp.format(formatter)
                + " | " + type
                + " | Amount: " + String.format("%.2f", amount)
                + " | Balance: " + String.format("%.2f", resultingBalance);
    }
}