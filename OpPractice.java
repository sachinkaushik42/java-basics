import java.util.Scanner;

public class OpPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = Integer.parseInt(sc.nextLine());

        System.out.print("Enter second number: ");
        int b = Integer.parseInt(sc.nextLine());

        // Arithmetic & Modulus Operator
        System.out.println("Addition: " + (a + b));
        System.out.println("Remainder: " + (a % b));

        // Relational & Logical Operator
        boolean bothPositive = (a > 0) && (b > 0);
        System.out.println("Both numbers positive? " + bothPositive);

        // Ternary Operator
        int max = (a > b) ? a : b;
        System.out.println("Greater number: " + max);

        sc.close();
    }
}
