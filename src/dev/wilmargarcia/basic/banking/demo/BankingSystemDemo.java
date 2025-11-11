package dev.wilmargarcia.basic.banking.demo;

import dev.wilmargarcia.basic.banking.model.*;
import dev.wilmargarcia.basic.banking.enums.TransactionType;

/**
 * Banking system demonstration application.
 *
 * Here we put into practice ALL the concepts explained in the blog:
 * - Classes and Objects
 * - Constructors
 * - Encapsulation
 * - Inheritance
 * - Polymorphism
 * - Interfaces
 * - Enums
 * - Generics
 */
public class BankingSystemDemo {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   🏦 BANKING SYSTEM - LEARNING JAVA WITH WIL 🏦          ║");
        System.out.println("║        Practical OOP Example in Java                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // ═══════════════════════════════════════════════════════════════
        // 1. OBJECT CREATION (Classes and Constructors)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("📌 Step 1: Creating customers (Objects from Customer Class)\n");

        // Constructor: the object is born with the data
        Customer customer1 = new Customer("Wilmar García", "123456789");
        Customer customer2 = new Customer("María López", "987654321");

        System.out.println("✅ " + customer1);
        System.out.println("✅ " + customer2);

        // ═══════════════════════════════════════════════════════════════
        // 2. INHERITANCE (SavingsAccount and CheckingAccount inherit from BankAccount)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 2: Creating accounts (Inheritance in action)\n");

        SavingsAccount savingsAccountWilmar = new SavingsAccount(
                "SAV-001",
                customer1,
                0.03  // 3% annual interest rate
        );

        CheckingAccount checkingAccountMaria = new CheckingAccount(
                "CHK-001",
                customer2,
                500000  // $500,000 overdraft
        );

        // Link accounts with customers
        customer1.addAccount(savingsAccountWilmar);
        customer2.addAccount(checkingAccountMaria);

        System.out.println("✅ " + savingsAccountWilmar);
        System.out.println("✅ " + checkingAccountMaria);

        // ═══════════════════════════════════════════════════════════════
        // 3. ENCAPSULATION (Protecting the balance)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 3: Performing operations (Encapsulation)");
        System.out.println("   The balance is protected, only modified via methods\n");

        // We can't do: savingsAccountWilmar.balance = 1000000; // ❌ Error: balance is private
        // We must use public methods:

        // ═══════════════════════════════════════════════════════════════
        // 4. POLYMORPHISM (Same method, different behavior)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 4: Transactions (Polymorphism in action)\n");

        // Create transactions - all are of type Transaction
        // but each behaves differently (Deposit vs Withdrawal)
        Transaction t1 = new Deposit(1000000, savingsAccountWilmar);
        Transaction t2 = new Deposit(800000, checkingAccountMaria);
        Transaction t3 = new Withdrawal(200000, savingsAccountWilmar);

        // Polymorphism: the execute() method does different things
        // depending on the concrete class (Deposit or Withdrawal)
        t1.execute();  // Executes deposit
        t2.execute();  // Executes deposit
        t3.execute();  // Executes withdrawal

        // ═══════════════════════════════════════════════════════════════
        // 5. INTERFACES (Transferable - contract that both accounts fulfill)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 5: Transfers (Interfaces)\n");
        System.out.println("Both accounts implement Transferable, but they do it differently:");
        System.out.println("- SavingsAccount: WITHOUT commission");
        System.out.println("- CheckingAccount: WITH $1,500 commission\n");

        // Transfer from savings account (without commission)
        savingsAccountWilmar.transfer(100000, checkingAccountMaria);

        // Transfer from checking account (with commission)
        checkingAccountMaria.transfer(50000, savingsAccountWilmar);

        // ═══════════════════════════════════════════════════════════════
        // 6. SUBCLASS SPECIFIC METHOD
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 6: Interest generation (Specific method)\n");
        savingsAccountWilmar.generateInterest();

        // ═══════════════════════════════════════════════════════════════
        // 7. GENERICS (Typed lists)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 7: Transaction history (Generics)\n");
        System.out.println("The transaction list uses Generics:");
        System.out.println("List<Transaction> - only accepts Transaction objects\n");

        savingsAccountWilmar.showHistory();
        checkingAccountMaria.showHistory();

        // ═══════════════════════════════════════════════════════════════
        // 8. ENUMS (Fixed and controlled values)
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n📌 Step 8: Using Enums (Fixed values)\n");
        System.out.println("Transaction types are defined in an Enum:");
        System.out.println("This prevents errors like writing 'withdrawOOOooo' instead of 'WITHDRAWAL'\n");

        for (TransactionType type : TransactionType.values()) {
            System.out.println("   - " + type + " (" + type.getDescription() + ")");
        }

        // ═══════════════════════════════════════════════════════════════
        // FINAL SUMMARY
        // ═══════════════════════════════════════════════════════════════
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    📊 FINAL SUMMARY                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("\n👤 " + customer1);
        System.out.println("   " + savingsAccountWilmar);

        System.out.println("\n👤 " + customer2);
        System.out.println("   " + checkingAccountMaria);

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              ✅ DEMONSTRATED CONCEPTS ✅                   ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ ✔ Classes and Objects                                     ║");
        System.out.println("║ ✔ Constructors                                            ║");
        System.out.println("║ ✔ Encapsulation (private + getters/setters)              ║");
        System.out.println("║ ✔ Inheritance (extends)                                   ║");
        System.out.println("║ ✔ Polymorphism (@Override)                                ║");
        System.out.println("║ ✔ Interfaces (implements)                                 ║");
        System.out.println("║ ✔ Enums (fixed values)                                    ║");
        System.out.println("║ ✔ Generics (List<T>)                                      ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        System.out.println("\n💡 Did you understand the concepts?");
        System.out.println("   Visit the blog: https://www.wilmargarcia.dev");
        System.out.println("   For more examples and explanations!\n");
    }
}
