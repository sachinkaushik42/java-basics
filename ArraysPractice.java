import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = Integer.parseInt(sc.nextLine());
        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        // Find Sum & Max
        int sum = 0;
        int max = arr[0];
        for (int num : arr) {
            sum += num;
            if (num > max) {
                max = num;
            }
        }

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Sum: " + sum);
        System.out.println("Max Element: " + max);

        sc.close();
    }
}
