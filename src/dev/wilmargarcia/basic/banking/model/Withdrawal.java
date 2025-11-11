package dev.wilmargarcia.basic.banking.model;

import dev.wilmargarcia.basic.banking.enums.TransactionType;

/**
 * Class representing a Bank Withdrawal.
 *
 * INHERITANCE: This class inherits from Transaction.
 * POLYMORPHISM: It implements the execute() method in its own way.
 */
public class Withdrawal extends Transaction {

    /**
     * Withdrawal constructor.
     *
     * @param amount  Amount to withdraw
     * @param account Account from which the withdrawal will be made
     */
    public Withdrawal(double amount, BankAccount account) {
        super(amount, TransactionType.WITHDRAWAL, account);
    }

    /**
     * Executes the withdrawal - specific implementation.
     * Same "execute" method, but different behavior than Deposit.
     */
    @Override
    public void execute() {
        System.out.println("\n🏦 Executing " + type.getDescription() + "...");
        try {
            account.withdraw(amount);
            account.registerTransaction(this);
        } catch (IllegalStateException e) {
            System.out.println("⚠️  Transaction cancelled: " + e.getMessage());
        }
    }
}
