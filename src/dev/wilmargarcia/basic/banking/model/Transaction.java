package dev.wilmargarcia.basic.banking.model;

import dev.wilmargarcia.basic.banking.enums.TransactionType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Base class representing a Bank Transaction.
 *
 * This class uses POLYMORPHISM:
 * The execute() method behaves differently depending on the subclass
 * (Deposit, Withdrawal, etc.)
 */
public abstract class Transaction {
    protected double amount;
    protected TransactionType type;
    protected LocalDateTime date;
    protected BankAccount account;

    /**
     * Transaction constructor.
     *
     * @param amount  Transaction amount
     * @param type    Transaction type (using the enum)
     * @param account Account associated with the transaction
     */
    public Transaction(double amount, TransactionType type, BankAccount account) {
        this.amount = amount;
        this.type = type;
        this.account = account;
        this.date = LocalDateTime.now();
    }

    /**
     * Abstract method that each transaction type must implement.
     * Here is POLYMORPHISM in action:
     * The same "execute" command, but each class does it differently.
     */
    public abstract void execute();

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] %s - $%.2f",
                date.format(formatter),
                type.getDescription(),
                amount);
    }
}
