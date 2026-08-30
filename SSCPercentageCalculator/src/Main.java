import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Student Name: ");
        String studentName = scanner.nextLine();

        System.out.println("Enter Marathi Marks: ");
        int marathi=scanner.nextInt();

        System.out.println("Enter Hindi Marks: ");
        int hindi=scanner.nextInt();

        System.out.print("Enter English Marks: ");
        int english = scanner.nextInt();

        System.out.print("Enter Mathematics Marks: ");
        int mathematics = scanner.nextInt();

        System.out.print("Enter Science Marks: ");
        int science = scanner.nextInt();

        int totalMarks =marathi+hindi+english+mathematics+science;

        double percentage=(totalMarks /500.0) *100;
        System.out.println("\n========== SSC RESULT ==========");
        System.out.println("Student Name : " + studentName);
        System.out.println("Marathi      : " + marathi);
        System.out.println("Hindi        : " + hindi);
        System.out.println("English      : " + english);
        System.out.println("Mathematics  : " + mathematics);
        System.out.println("Science      : " + science);
        System.out.println("Total Marks  : " + totalMarks + " / 500");
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("===============================");
    }

}