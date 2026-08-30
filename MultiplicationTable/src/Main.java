import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String choice = "yes";

        while (choice.equalsIgnoreCase("yes")) {

            System.out.print("Enter a number: ");
            int number = scanner.nextInt();

            for (int i = 1; i <= 10; i++) {

                System.out.println(number + " x " + i + " = " + (number * i));

            }

            System.out.print("Do you want another table? (yes/no): ");
            choice = scanner.next();

        }

        System.out.println("Program ended.");

    }
}