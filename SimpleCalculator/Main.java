import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double firstNumber = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        System.out.print("Enter second number: ");
        double secondNumber = scanner.nextDouble();

        double result;

        switch (operator) {

            case '+':
                result = firstNumber + secondNumber;
                break;

            case '-':
                result = firstNumber - secondNumber;
                break;

            case '*':
                result = firstNumber * secondNumber;
                break;

            case '/':
                if (secondNumber == 0) {
                    System.out.println("Cannot divide by zero.");
                    return;
                }
                result = firstNumber / secondNumber;
                break;

            default:
                result = 0;
                System.out.println("Invalid operator");
        }

        System.out.println("Result: " + result);
    }
}