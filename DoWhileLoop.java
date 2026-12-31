import java.util.Scanner;

public class DoWhileLoopPractice {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Input Validation (Keeps asking until a positive number is entered)
        int num;
        do {
            System.out.print("Enter a positive number: ");
            num = sc.nextInt();
        } while (num <= 0);
        System.out.println("Valid number entered: " + num);

        // 2. Simple Menu-Driven Program
        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Check Even or Odd");
            System.out.println("2. Find Square");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> System.out.println(num + (num % 2 == 0 ? " is Even" : " is Odd"));
                case 2 -> System.out.println("Square of " + num + " is " + (num * num));
                case 3 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
