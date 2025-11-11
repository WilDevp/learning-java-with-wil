package dev.wilmargarcia.basic.banking.interfaces;

import dev.wilmargarcia.basic.banking.model.BankAccount;

/**
 * Interface that defines the contract for accounts that can perform transfers.
 *
 * An interface says "WHAT" must be done, but not "HOW".
 * It's like a contract: if you implement this, you guarantee you'll have this method.
 */
public interface Transferable {
    /**
     * Transfers money from this account to a destination account.
     *
     * @param amount      Amount of money to transfer
     * @param destination Bank account that will receive the money
     */
    void transfer(double amount, BankAccount destination);
}
