package dev.wilmargarcia.basic.banking.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class representing a Bank Account.
 *
 * This class uses ENCAPSULATION: the balance is private and can only be
 * modified through controlled methods (deposit, withdraw).
 *
 * Other classes like SavingsAccount and CheckingAccount INHERIT from this.
 */
public class BankAccount {
    private String accountNumber;
    private double balance;  // Private - nobody can touch it directly
    private Customer owner;
    private List<Transaction> transactionHistory;

    /**
     * Bank account constructor.
     *
     * @param accountNumber Unique account number
     * @param owner         Customer who owns the account
     */
    public BankAccount(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    /**
     * Gets the current balance.
     * We show the balance, but without exposing it directly.
     */
    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    /**
     * Deposits money into the account safely.
     *
     * @param amount Amount to deposit
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        balance += amount;
        System.out.println("💰 Successful deposit: $" + amount);
        System.out.println("   New balance: $" + balance);
    }

    /**
     * Withdraws money from the account if there are sufficient funds.
     *
     * @param amount Amount to withdraw
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient funds. Current balance: $" + balance);
            throw new IllegalStateException("Insufficient funds");
        }
        balance -= amount;
        System.out.println("💸 Successful withdrawal: $" + amount);
        System.out.println("   New balance: $" + balance);
    }

    /**
     * Registers a transaction in the history.
     *
     * @param transaction The transaction to register
     */
    public void registerTransaction(Transaction transaction) {
        transactionHistory.add(transaction);
    }

    /**
     * Shows the transaction history.
     */
    public void showHistory() {
        System.out.println("\n📋 Transaction History - Account: " + accountNumber);
        System.out.println("═══════════════════════════════════════════════════");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions registered.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t);
            }
        }
        System.out.println("═══════════════════════════════════════════════════");
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "number='" + accountNumber + '\'' +
                ", balance=$" + balance +
                ", owner=" + owner.getName() +
                '}';
    }
}
