package bank;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private HashMap<Integer, Account> accounts;
    private HashMap<Integer, ArrayList<Transaction>> transactions;
    private int nextAccountNumber;
    private final Object accountLock = new Object();

    public Bank() {
        accounts = FileHandler.loadAccounts();
        transactions = FileHandler.loadTransactions();
        nextAccountNumber = 1000;
        for (int accNo : accounts.keySet()) {
            if (accNo >= nextAccountNumber) nextAccountNumber = accNo + 1;
        }
    }

    public int createAccount(String name, String email, String type, double initialDeposit)
            throws InvalidAmountException {
        if (initialDeposit < 0)
            throw new InvalidAmountException("Initial deposit cannot be negative.");
        synchronized (accountLock) {
            int accNo = nextAccountNumber++;
            Account acc = type.equalsIgnoreCase("S")
                    ? new SavingsAccount(accNo, name, email, initialDeposit)
                    : new CurrentAccount(accNo, name, email, initialDeposit);
            accounts.put(accNo, acc);
            addTransaction(accNo, new Transaction(Transaction.Type.CREATE, accNo, initialDeposit,
                    acc.getBalance(), "Account created"));
            return accNo;
        }
    }

    public void deposit(int accountNumber, double amount)
            throws InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException("Deposit amount must be positive.");
        Account acc = accounts.get(accountNumber);
        if (acc == null)
            throw new IllegalArgumentException("Account not found.");
        acc.deposit(amount);
        addTransaction(accountNumber, new Transaction(Transaction.Type.DEPOSIT, accountNumber,
                amount, acc.getBalance(), "Deposit"));
    }

    public void withdraw(int accountNumber, double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal amount must be positive.");
        Account acc = accounts.get(accountNumber);
        if (acc == null)
            throw new IllegalArgumentException("Account not found.");
        synchronized (acc) {
            double available = acc.getBalance();
            if (acc instanceof CurrentAccount) {
                double allowed = available + ((CurrentAccount) acc).getOverdraftLimit();
                if (amount > allowed)
                    throw new InsufficientFundsException("Insufficient funds including overdraft.");
            } else {
                if (amount > available)
                    throw new InsufficientFundsException("Insufficient funds.");
            }
            acc.withdraw(amount);
            addTransaction(accountNumber, new Transaction(Transaction.Type.WITHDRAWAL, accountNumber,
                    amount, acc.getBalance(), "Withdrawal"));
        }
    }

    private void addTransaction(int accountNumber, Transaction txn) {
        synchronized (transactions) {
            transactions.computeIfAbsent(accountNumber, k -> new ArrayList<>()).add(txn);
        }
    }

    public double checkBalance(int accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null)
            throw new IllegalArgumentException("Account not found.");
        return acc.getBalance();
    }

    public ArrayList<Transaction> getTransactions(int accountNumber) {
        return new ArrayList<>(transactions.getOrDefault(accountNumber, new ArrayList<>()));
    }

    public Map<Integer, Account> listAllAccounts() {
        return accounts;
    }

    public void saveAll() throws IOException {
        synchronized (accountLock) {
            FileHandler.saveAccounts(accounts);
            FileHandler.saveTransactions(transactions);
        }
    }

    public void autoSave() {
        try {
            saveAll();
            System.out.println("[AutoSave] Data saved successfully.");
        } catch (IOException e) {
            System.out.println("[AutoSave] Failed to save data: " + e.getMessage());
        }
    }
}
