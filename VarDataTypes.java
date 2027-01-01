import java.util.Scanner;

public class VarDataTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Are you a student (true/false): ");
        boolean isStudent = sc.nextBoolean();

        // Explicit type casting (double to int)
        int roundedPercentage = (int) percentage;

        System.out.println("\n--- Summary ---");
        System.out.println("Age: " + age);
        System.out.println("Exact Percentage: " + percentage);
        System.out.println("Rounded Percentage: " + roundedPercentage);
        System.out.println("Student Status: " + isStudent);

        sc.close();
    }
}
