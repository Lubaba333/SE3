package transactions;

import accounts.Account;
import java.time.LocalDateTime;

public class Transaction {

    public enum Type { DEPOSIT, WITHDRAW, TRANSFER }

    private Type type;
    private Account from;
    private Account to;
    private double amount;
    private LocalDateTime date;

    public Transaction(Type type, Account from, Account to, double amount) {
        this.type = type;
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public Type getType() { return type; }
    public Account getFrom() { return from; }
    public Account getTo() { return to; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
}
