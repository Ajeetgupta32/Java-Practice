package Pratice3;

import java.util.ArrayList;
import java.util.List;

class BankAccount {
    private double balance;
    private String name;
    private final int accountNumber;
    private static int totalAccounts = 0;
    private List<String> transactionHistory;
    private double interestRate = 0.02; // 2% annual interest

    // Constructor
    public BankAccount(double balance, String name, int accountNumber) {
        this.balance = balance;
        this.name = name;
        this.accountNumber = accountNumber;
        this.transactionHistory = new ArrayList<>();
        totalAccounts++;
        addTransaction("Account created with initial balance: $" + balance);
    }

    // Additional constructor with default balance
    public BankAccount(String name, int accountNumber) {
        this(0.0, name, accountNumber);
    }

    // Getters
    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public List<String> getTransactionHistory() {
        return new ArrayList<>(transactionHistory); // Return a copy for encapsulation
    }

    // Setters with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
            addTransaction("Account name changed to: " + name);
        } else {
            System.out.println("Invalid name provided");
        }
    }

    public void setInterestRate(double interestRate) {
        if (interestRate >= 0 && interestRate <= 0.1) { // Max 10% interest
            this.interestRate = interestRate;
            addTransaction("Interest rate changed to: " + (interestRate * 100) + "%");
        } else {
            System.out.println("Invalid interest rate. Must be between 0% and 10%");
        }
    }

    // Enhanced Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            String message = String.format("Deposited: $%.2f", amount);
            System.out.println(message);
            addTransaction(message);
        } else {
            System.out.println("Invalid deposit amount. Amount must be positive.");
        }
    }

    // Enhanced Withdraw Method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Amount must be positive.");
        } else if (amount > balance) {
            System.out.printf("Insufficient balance. Current balance: $%.2f, Attempted withdrawal: $%.2f%n",
                    balance, amount);
        } else {
            balance -= amount;
            String message = String.format("Withdrawn: $%.2f", amount);
            System.out.println(message);
            addTransaction(message);
        }
    }

    // Transfer money to another account
    public void transfer(BankAccount destination, double amount) {
        if (destination == null) {
            System.out.println("Destination account cannot be null");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid transfer amount. Amount must be positive.");
        } else if (amount > balance) {
            System.out.printf("Insufficient balance for transfer. Current balance: $%.2f%n", balance);
        } else {
            this.withdraw(amount);
            destination.deposit(amount);
            String message = String.format("Transferred: $%.2f to account: %d", amount, destination.getAccountNumber());
            addTransaction(message);
            System.out.println("Transfer completed successfully");
        }
    }

    // Apply interest to the account
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        String message = String.format("Interest applied: $%.2f at rate %.1f%%", interest, interestRate * 100);
        addTransaction(message);
        System.out.println(message);
    }

    // Private helper method to add transactions
    private void addTransaction(String transaction) {
        transactionHistory.add(java.time.LocalDateTime.now() + " - " + transaction);
    }

    // Display account summary
    public void displayAccountSummary() {
        System.out.println("\n=== Account Summary ===");
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.printf("Current Balance: $%.2f%n", balance);
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
        System.out.println("======================");
    }

    // Display transaction history
    public void displayTransactionHistory() {
        System.out.println("\n=== Transaction History for Account " + accountNumber + " ===");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet");
        } else {
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("================================");
    }

    // Override toString method
    @Override
    public String toString() {
        return String.format("BankAccount[Name='%s', Account#=%d, Balance=$%.2f]",
                name, accountNumber, balance);
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        // Create accounts
        BankAccount acc1 = new BankAccount(1000, "John Smith", 12345);
        BankAccount acc2 = new BankAccount("Jane Doe", 67890);

        // Display initial account summaries
        acc1.displayAccountSummary();
        acc2.displayAccountSummary();

        // Perform operations on first account
        System.out.println("\n--- Operations on John's Account ---");
        acc1.deposit(2000);
        acc1.withdraw(3000);
        acc1.withdraw(500); // Attempt insufficient balance
        acc1.setName("Johnathan Smith");

        // Perform operations on second account
        System.out.println("\n--- Operations on Jane's Account ---");
        acc2.deposit(5000);
        acc2.setInterestRate(0.03);
        acc2.applyInterest();

        // Transfer money between accounts
        System.out.println("\n--- Transfer Operation ---");
        acc1.transfer(acc2, 100);

        // Display final states
        System.out.println("\n--- Final Account States ---");
        acc1.displayAccountSummary();
        acc2.displayAccountSummary();

        // Display transaction histories
        acc1.displayTransactionHistory();
        acc2.displayTransactionHistory();

        // Display total number of accounts
        System.out.println("\nTotal Bank Accounts: " + BankAccount.getTotalAccounts());
    }
}