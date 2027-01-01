import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. if- else if ladder
        System.out.print("Enter marks (0-100): ");
        int marks = Integer.parseInt(sc.nextLine());

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }

        // 2. Switch Statement
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        System.out.println("Day type: " + dayType);

        sc.close();
    }
}
