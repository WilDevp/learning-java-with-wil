package dev.wilmargarcia.basic.banking.enums;

/**
 * Enum representing the available types of banking transactions.
 * We use enums to have a FIXED list of valid values and avoid errors.
 */
public enum TransactionType {
    DEPOSIT("Deposit"),
    WITHDRAWAL("Withdrawal"),
    TRANSFER("Transfer");

    private final String description;

    TransactionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
