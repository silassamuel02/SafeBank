package bank;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Type { DEPOSIT, WITHDRAWAL, CREATE }

    private Type type;
    private int accountNumber;
    private double amount;
    private Date timestamp;
    private double postBalance;
    private String note;

    public Transaction(Type type, int accountNumber, double amount, double postBalance, String note) {
        this.type = type;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.postBalance = postBalance;
        this.note = note;
        this.timestamp = new Date();
    }

    public Type getType() { return type; }
    public int getAccountNumber() { return accountNumber; }
    public double getAmount() { return amount; }
    public double getPostBalance() { return postBalance; }
    public Date getTimestamp() { return timestamp; }
    public String getNote() { return note; }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("%s | %s | Amount: %.2f | Balance after: %.2f | Note: %s",
                sdf.format(timestamp), type, amount, postBalance, note);
    }
}
