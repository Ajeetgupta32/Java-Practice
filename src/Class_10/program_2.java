package Class_10;

class Bank {
    private int accountNumber;
    private int balance;

    public Bank(int accountNumber, int initialBalance) {
        this.accountNumber = accountNumber;
        if (initialBalance > 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Initial balance must be greater than zero.");
        }
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (balance - amount > 0) {
            balance -= amount;
            System.out.println("Withdrew " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Withdrawal denied. Balance cannot go to zero or negative.");
        }
    }

    public int checkBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}

public class program_2 {
    public static void main(String[] args) {
        Bank account = new Bank(12345, 1000);
        account.deposit(500);
        account.withdraw(700);
        account.withdraw(800);
        System.out.println("Balance: " + account.checkBalance());
    }
}
