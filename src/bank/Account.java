package bank;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    protected int accountNumber;
    protected String name;
    protected String email;
    protected double balance;
    protected Date createdAt;

    public Account(int accountNumber, String name, String email, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.email = email;
        this.balance = initialDeposit;
        this.createdAt = new Date();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public synchronized void deposit(double amount) {
        this.balance += amount;
    }

    public synchronized void withdraw(double amount) {
        this.balance -= amount;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public abstract String getAccountType();

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return String.format("Account[%d] %s | %s | Type: %s | Balance: %.2f | Created: %s",
                accountNumber, name, email, getAccountType(), balance, sdf.format(createdAt));
    }
}
