package dev.wilmargarcia.basic.banking.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a Bank Customer.
 *
 * This is a CLASS = the MOLD.
 * With this mold we can create many Customer objects.
 */
public class Customer {
    // Private attributes (encapsulation - protecting the data)
    private String name;
    private String documentId;
    private List<BankAccount> accounts; // A customer can have multiple accounts

    /**
     * Constructor - the object is born with this data.
     * Without a constructor, the object would be born "naked" (without data).
     * With a constructor, the object is born "armed", ready to work.
     *
     * @param name       Customer name
     * @param documentId Identity document number
     */
    public Customer(String name, String documentId) {
        this.name = name;
        this.documentId = documentId;
        this.accounts = new ArrayList<>(); // Using Generics - only accepts BankAccount
    }

    // Public methods to access private data (getters)
    public String getName() {
        return name;
    }

    public String getDocumentId() {
        return documentId;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }

    /**
     * Adds a bank account to the customer.
     *
     * @param account The account to add
     */
    public void addAccount(BankAccount account) {
        this.accounts.add(account);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", documentId='" + documentId + '\'' +
                ", accountCount=" + accounts.size() +
                '}';
    }
}
