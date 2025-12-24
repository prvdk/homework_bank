import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final TransactionType type;
    private final double amount;
    private final String fromAccountNumber; // может быть null
    private final String toAccountNumber;   // может быть null
    private final LocalDateTime timestamp;
    private final boolean success;
    private final String message;

    public Transaction(
            TransactionType type,
            double amount,
            String fromAccountNumber,
            String toAccountNumber,
            boolean success,
            String message
    ) {
        this.type = type;
        this.amount = amount;
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
        this.success = success;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    public String getToAccountNumber() {
        return toAccountNumber;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String formatForPrint() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String ts = timestamp.format(fmt);
        String from = (fromAccountNumber == null) ? "-" : fromAccountNumber;
        String to = (toAccountNumber == null) ? "-" : toAccountNumber;
        return "[" + ts + "] " +
                type +
                " amount=" + String.format("%.2f", amount) +
                " from=" + from +
                " to=" + to +
                " success=" + success +
                " message=" + message;
    }
}
