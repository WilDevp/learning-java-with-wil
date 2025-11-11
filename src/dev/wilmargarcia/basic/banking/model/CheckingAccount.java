package dev.wilmargarcia.basic.banking.model;

import dev.wilmargarcia.basic.banking.interfaces.Transferable;

/**
 * Class representing a Checking Account.
 *
 * INHERITANCE: Inherits from BankAccount.
 * INTERFACE: Implements Transferable, but with a difference:
 *            charges commission per transfer (different behavior than SavingsAccount).
 *
 * Here we see how the SAME INTERFACE can have DIFFERENT IMPLEMENTATIONS.
 */
public class CheckingAccount extends BankAccount implements Transferable {

    private static final double TRANSFER_COMMISSION = 1500; // Fixed commission
    private double overdraftLimit; // How much it can go negative

    /**
     * Checking account constructor.
     *
     * @param accountNumber  Account number
     * @param owner          Customer owner
     * @param overdraftLimit Allowed overdraft limit (negative balance)
     */
    public CheckingAccount(String accountNumber, Customer owner, double overdraftLimit) {
        super(accountNumber, owner);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    /**
     * Implementation of the Transferable contract.
     * Unlike SavingsAccount, this account CHARGES COMMISSION.
     *
     * Same contract, different implementation = POLYMORPHISM.
     *
     * @param amount      Amount to transfer
     * @param destination Account that will receive the money
     */
    @Override
    public void transfer(double amount, BankAccount destination) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        double totalAmount = amount + TRANSFER_COMMISSION;

        System.out.println("\n🔄 Initiating transfer (Checking Account)...");
        System.out.println("   From: " + getAccountNumber() + " (" + getOwner().getName() + ")");
        System.out.println("   To: " + destination.getAccountNumber() + " (" + destination.getOwner().getName() + ")");
        System.out.println("   Amount: $" + amount);
        System.out.println("   Commission: $" + TRANSFER_COMMISSION);
        System.out.println("   Total to deduct: $" + totalAmount);

        try {
            this.withdraw(totalAmount);       // Deducts amount + commission
            destination.deposit(amount);      // Credits only the amount (without commission)
            System.out.println("✅ Transfer successful!");
        } catch (IllegalStateException e) {
            System.out.println("❌ Transfer failed: " + e.getMessage());
        }
    }

    /**
     * Withdrawal with allowed overdraft.
     * Override of the parent method to add overdraft logic.
     */
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        double availableBalance = getBalance() + overdraftLimit;

        if (amount > availableBalance) {
            System.out.println("❌ Insufficient funds even with overdraft.");
            System.out.println("   Current balance: $" + getBalance());
            System.out.println("   Overdraft limit: $" + overdraftLimit);
            System.out.println("   Total available: $" + availableBalance);
            throw new IllegalStateException("Insufficient funds");
        }

        super.withdraw(amount); // Uses the parent's method to make the withdrawal
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "number='" + getAccountNumber() + '\'' +
                ", balance=$" + getBalance() +
                ", owner=" + getOwner().getName() +
                ", overdraft=$" + overdraftLimit +
                '}';
    }
}
