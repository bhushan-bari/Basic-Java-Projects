import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();

        System.out.print("Enter Total Working Days: ");
        int totalWorkingDays = scanner.nextInt();

        if (totalWorkingDays <= 0) {
            System.out.println("Invalid total working days.");
            return;
        }

        System.out.print("Enter Days Present: ");
        int daysPresent = scanner.nextInt();

        if (daysPresent < 0 || daysPresent > totalWorkingDays) {
            System.out.println("Invalid days present.");
            return;
        }

        double attendancePercentage =
                (daysPresent / (double) totalWorkingDays) * 100;

        String status;

        if (attendancePercentage >= 75) {
            status = "Eligible";
        } else {
            status = "Not Eligible";
        }

        System.out.println("\n========== ATTENDANCE REPORT ==========");

        System.out.println("Student Name       : " + studentName);
        System.out.println("Total Working Days : " + totalWorkingDays);
        System.out.println("Days Present       : " + daysPresent);
        System.out.println("Attendance         : " + attendancePercentage + "%");
        System.out.println("Status             : " + status);

        System.out.println("=======================================");

    }
}