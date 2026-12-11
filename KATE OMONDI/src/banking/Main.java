
package src.banking;

public class Main {

    public static void main(String[] args) {

        // Creating the first account using default constructor
        BankAccount account1 = new BankAccount();

        // Modifying account details using setters
        account1.setAccountNumber("BK001");
        account1.setAccountHolder("John");
        account1.setAccountType("Savings");

        // Creating the second account using parameterised constructor
        BankAccount account2 = new BankAccount(
            "BK002", "Mary", "Current", 5000
        );

        // Displaying account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // Accessing information using getters
        System.out.println("\nAccount Holder: " +
                           account1.getAccountHolder());

        System.out.println("Current Balance: " +
                           account2.getBalance());

        // Depositing money
        System.out.println("\n--- DEPOSIT TEST ---");
        account1.deposit(3000);

        // Withdrawing money
        System.out.println("\n--- WITHDRAWAL TEST ---");
        account2.withdraw(1000);

        // Testing invalid transactions
        System.out.println("\n--- INVALID TRANSACTION TEST ---");
        account1.deposit(-500);
        account2.withdraw(10000);

        // Displaying updated account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}

