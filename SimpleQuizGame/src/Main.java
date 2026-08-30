import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int score = 0;

        // Questions
        String[] questions = {
                "Which keyword is used to create an object?",
                "Which data type stores whole numbers?",
                "Which keyword is used to inherit a class?",
                "Which keyword is used to create a subclass relationship?",
                "Which keyword prevents a method from being overridden?"
        };

        // Correct answers
        int[] correctAnswers = {2, 3, 2, 1, 2};

        // Options
        String[][] options = {
                {"class", "new", "object", "create"},
                {"double", "String", "int", "boolean"},
                {"implements", "extends", "inherits", "super"},
                {"extends", "static", "final", "private"},
                {"static", "final", "private", "protected"}
        };

        // Quiz loop
        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQ" + (i + 1) + ". " + questions[i]);

            // Display options
            for (int j = 0; j < options[i].length; j++) {
                System.out.println((j + 1) + ". " + options[i][j]);
            }

            // Take answer
            System.out.print("Your answer: ");
            int answer = scanner.nextInt();

            // Check answer
            if (answer == correctAnswers[i]) {
                System.out.println("Correct! ✅");
                score++;
            } else {
                System.out.println("Wrong! ❌");
            }
        }

        // Calculate percentage
        double percentage = (score / (double) questions.length) * 100;

        // Display result
        System.out.println("\n========== QUIZ RESULT ==========");

        System.out.println("Score      : " + score + " / " + questions.length);
        System.out.println("Percentage : " + percentage + "%");

        System.out.println("=================================");

        scanner.close();
    }
}