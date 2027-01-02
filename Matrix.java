import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix (N): ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        System.out.println("Enter " + (n * n) + " elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int primaryDiagonalSum = 0;
        System.out.println("\nMatrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
                if (i == j) {
                    primaryDiagonalSum += matrix[i][j];
                }
            }
            System.out.println();
        }

        System.out.println("Primary Diagonal Sum: " + primaryDiagonalSum);
        sc.close();
    }
}
