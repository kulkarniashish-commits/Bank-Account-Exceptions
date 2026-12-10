
public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: "
                + account.getBalance());

        account.deposit(500);

        System.out.println("After Deposit: "
                + account.getBalance());

        try {
            account.withdraw(300);
            System.out.println("After Withdrawal: "
                    + account.getBalance());

            account.withdraw(2000);
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Current Balance: "
                + account.getBalance());

        account.printTransactions();
    }
}
