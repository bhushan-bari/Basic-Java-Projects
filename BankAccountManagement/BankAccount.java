public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            System.out.println("\nDeposit successful! ✅");
            System.out.println("Deposited Amount : ₹" + amount);
            System.out.println("Current Balance  : ₹" + balance);

        } else {
            System.out.println("\nInvalid amount.");
            System.out.println("Deposit amount must be greater than ₹0.");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("\nInvalid amount.");
            System.out.println("Withdrawal amount must be greater than ₹0.");

        } else if (amount > balance) {

            System.out.println("\nInsufficient balance. ❌");

        } else {

            balance -= amount;

            System.out.println("\nWithdrawal successful! ✅");
            System.out.println("Withdrawn Amount : ₹" + amount);
            System.out.println("Current Balance  : ₹" + balance);
        }
    }

    // Check balance
    public void checkBalance() {

        System.out.println("\nCurrent Balance: ₹" + balance);
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance        : ₹" + balance);
        System.out.println("=====================================");
    }
}