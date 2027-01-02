import java.util.Scanner;

public class WhileLoopPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a multi-digit number: ");
        int original = sc.nextInt();
        int temp = original;
        int reversed = 0;
        int digitSum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reversed = (reversed * 10) + digit;
            digitSum += digit;
            temp /= 10;
        }

        System.out.println("Reversed Number: " + reversed);
        System.out.println("Sum of Digits: " + digitSum);
        System.out.println("Is Palindrome? " + (original == reversed));

        sc.close();
    }
}
