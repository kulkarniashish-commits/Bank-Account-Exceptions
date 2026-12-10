
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private double balance;
    private List<String> transactions;

    public BankAccount(double balance) {
        this.balance = balance;
        transactions = new ArrayList<>();
        transactions.add("Account opened with balance: " + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds! Withdrawal denied."
            );
        }

        balance -= amount;
        transactions.add("Withdrawn: " + amount);
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactions() {
        System.out.println("Transaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
