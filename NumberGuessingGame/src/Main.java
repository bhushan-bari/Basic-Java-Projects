import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int attempts = 0;
        while (true) {

            System.out.print("Guess a number between 1 and 100: ");
            int guess = scanner.nextInt();

            attempts++;

            if (guess == secretNumber) {
                System.out.println("Correct! 🎉");
                System.out.println("You guessed the number in " + attempts + " attempts.");
                break;
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
        }

    }
}