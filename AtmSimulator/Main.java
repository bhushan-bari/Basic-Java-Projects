import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double balance = 5000.00;
        int choice;

        System.out.println("================================");
        System.out.println("        WELCOME TO ATM");
        System.out.println("================================");

        while (true) {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    // Check Balance
                    System.out.println("\nCurrent Balance: ₹" + balance);
                    break;

                case 2:
                    // Deposit Money
                    System.out.print("\nEnter deposit amount: ₹");
                    double depositAmount = scanner.nextDouble();

                    if (depositAmount > 0) {
                        balance += depositAmount;

                        System.out.println("Amount deposited successfully.");
                        System.out.println("Updated Balance: ₹" + balance);
                    } else {
                        System.out.println("Invalid amount. Deposit must be greater than ₹0.");
                    }

                    break;

                case 3:
                    // Withdraw Money
                    System.out.print("\nEnter withdrawal amount: ₹");
                    double withdrawalAmount = scanner.nextDouble();

                    if (withdrawalAmount <= 0) {

                        System.out.println("Invalid amount. Withdrawal must be greater than ₹0.");

                    } else if (withdrawalAmount > balance) {

                        System.out.println("Insufficient balance.");

                    } else {

                        balance -= withdrawalAmount;

                        System.out.println("Please collect your cash.");
                        System.out.println("Updated Balance: ₹" + balance);
                    }

                    break;

                case 4:
                    // Exit
                    System.out.println("\nThank you for using the ATM.");
                    System.out.println("Have a nice day! 👋");

                    scanner.close();
                    return;

                default:
                    System.out.println("\nInvalid choice.");
                    System.out.println("Please select an option between 1 and 4.");
            }
        }
    }
}