public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Amina", 100.00);
        account.deposit(50.00);
        account.displayBalance();
    }
}

class BankAccount {
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited %.2f for %s.%n", amount, accountHolder);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    void displayBalance() {
        System.out.printf("%s's balance = %.2f%n", accountHolder, balance);
    }
}
