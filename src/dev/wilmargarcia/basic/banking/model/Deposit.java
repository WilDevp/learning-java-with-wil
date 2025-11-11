package dev.wilmargarcia.basic.banking.model;

import dev.wilmargarcia.basic.banking.enums.TransactionType;

/**
 * Class representing a Bank Deposit.
 *
 * INHERITANCE: This class inherits from Transaction.
 * POLYMORPHISM: It implements the execute() method in its own way.
 */
public class Deposit extends Transaction {

    /**
     * Deposit constructor.
     *
     * @param amount  Amount to deposit
     * @param account Account where the deposit will be made
     */
    public Deposit(double amount, BankAccount account) {
        super(amount, TransactionType.DEPOSIT, account);
    }

    /**
     * Executes the deposit - specific implementation.
     * Here is polymorphism: same method, different behavior.
     */
    @Override
    public void execute() {
        System.out.println("\n🏦 Executing " + type.getDescription() + "...");
        account.deposit(amount);
        account.registerTransaction(this);
    }
}
