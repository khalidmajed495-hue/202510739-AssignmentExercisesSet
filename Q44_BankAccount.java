class BankAccount {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + "'s balance = " + balance);
    }
}

public class Q44_BankAccount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountHolder = "Ali";
        account.balance = 500;

        account.displayBalance();
        account.deposit(200);
        account.displayBalance();
    }
}
