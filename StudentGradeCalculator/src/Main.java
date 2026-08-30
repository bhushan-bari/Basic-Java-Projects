import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter Marathi Marks: ");
        int marathi = scanner.nextInt();

        System.out.print("Enter Hindi Marks: ");
        int hindi = scanner.nextInt();

        System.out.print("Enter English Marks: ");
        int english = scanner.nextInt();

        System.out.print("Enter Mathematics Marks: ");
        int mathematics = scanner.nextInt();

        System.out.print("Enter Science Marks: ");
        int science = scanner.nextInt();

        int totalMarks = marathi + hindi + english + mathematics + science;
        double percentage = (totalMarks / 500.0) * 100;

        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        String result;
        if (percentage >= 35) {
            result = "PASS";
        } else {
            result = "FAIL";
        }
        System.out.println("\n========== STUDENT RESULT ==========");

        System.out.println("Student Name : " + studentName);
        System.out.println("Total Marks  : " + totalMarks + " / 500");
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("Grade        : " + grade);
        System.out.println("Result       : " + result);

        System.out.println("=====================================");
    }
}