import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("     BANK ACCOUNT MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // Create account
        System.out.print("\nEnter Account Number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String accountHolder = scanner.nextLine();

        System.out.print("Enter Initial Balance: ₹");
        double initialBalance = scanner.nextDouble();

        BankAccount account =
                new BankAccount(accountNumber, accountHolder, initialBalance);

        System.out.println("\nAccount created successfully! ✅");

        // Menu
        while (true) {

            System.out.println("\n========== BANK MENU ==========");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");
            System.out.println("===============================");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("\nEnter deposit amount: ₹");
                    double depositAmount = scanner.nextDouble();

                    account.deposit(depositAmount);

                    break;

                case 2:

                    System.out.print("\nEnter withdrawal amount: ₹");
                    double withdrawalAmount = scanner.nextDouble();

                    account.withdraw(withdrawalAmount);

                    break;

                case 3:

                    account.checkBalance();

                    break;

                case 4:

                    account.displayAccountDetails();

                    break;

                case 5:

                    System.out.println("\nThank you for using Bank Account Management System. 👋");

                    scanner.close();
                    return;

                default:

                    System.out.println("\nInvalid choice.");
                    System.out.println("Please select an option between 1 and 5.");
            }
        }
    }
}