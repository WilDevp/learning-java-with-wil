package dev.wilmargarcia.basic.banking.model;

import dev.wilmargarcia.basic.banking.interfaces.Transferable;

/**
 * Class representing a Savings Account.
 *
 * INHERITANCE: Inherits from BankAccount (reuses code).
 * INTERFACE: Implements Transferable (fulfills the contract to be able to transfer).
 */
public class SavingsAccount extends BankAccount implements Transferable {

    private double interestRate;

    /**
     * Savings account constructor.
     *
     * @param accountNumber Account number
     * @param owner         Customer owner
     * @param interestRate  Annual interest rate (example: 0.03 = 3%)
     */
    public SavingsAccount(String accountNumber, Customer owner, double interestRate) {
        super(accountNumber, owner);  // Calls the parent constructor
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    /**
     * Savings account specific method: generates interest.
     */
    public void generateInterest() {
        double interest = getBalance() * interestRate;
        System.out.println("\n💵 Generating interest...");
        System.out.println("   Rate: " + (interestRate * 100) + "%");
        System.out.println("   Interest generated: $" + interest);
        deposit(interest);
    }

    /**
     * Implementation of the Transferable contract.
     * The savings account transfers without commission.
     *
     * @param amount      Amount to transfer
     * @param destination Account that will receive the money
     */
    @Override
    public void transfer(double amount, BankAccount destination) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        System.out.println("\n🔄 Initiating transfer...");
        System.out.println("   From: " + getAccountNumber() + " (" + getOwner().getName() + ")");
        System.out.println("   To: " + destination.getAccountNumber() + " (" + destination.getOwner().getName() + ")");
        System.out.println("   Amount: $" + amount);

        try {
            this.withdraw(amount);           // Deducts from the source account
            destination.deposit(amount);      // Credits to the destination account
            System.out.println("✅ Transfer successful!");
        } catch (IllegalStateException e) {
            System.out.println("❌ Transfer failed: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "number='" + getAccountNumber() + '\'' +
                ", balance=$" + getBalance() +
                ", owner=" + getOwner().getName() +
                ", interestRate=" + (interestRate * 100) + "%" +
                '}';
    }
}
