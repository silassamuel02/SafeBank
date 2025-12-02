package bank;

public class CurrentAccount extends Account {
    private static final long serialVersionUID = 1L;
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String name, String email, double initialDeposit) {
        super(accountNumber, name, email, initialDeposit);
        this.overdraftLimit = 5000.0; // example overdraft
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}
