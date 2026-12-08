public class BankAccount {
    private final String holder;
    private double balance;

    public BankAccount(String holder, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.holder = holder;
        this.balance = initialBalance;
    }

    public String getHolder() {
        return holder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be positive");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Cannot withdraw Rs." + amount + ", available balance is Rs." + balance);
        }
        balance -= amount;
    }
}
