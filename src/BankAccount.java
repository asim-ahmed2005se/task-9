public class BankAccount {
    private final String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds. Available balance: $" + balance + ", Requested: $" + amount
            );
        }
        balance -= amount;
        System.out.println("Success! Withdrew $" + amount + ". New balance: $" + balance);
    }

    public void calculateSplitPayment(int totalBill, int peopleCount) {
        int sharePerPerson = totalBill / peopleCount;
        System.out.println("Each person pays: $" + sharePerPerson);
    }
}
//branch 4 commit 2