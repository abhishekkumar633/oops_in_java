import java.util.Scanner;

class Multiplication {

    void multiply(int a[][], int b[][], int row1, int col1, int col2) {
        int result[][] = new int[row1][col2];

        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                for (int k = 0; k < col1; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        // Print result
        System.out.println("Resultant Matrix:");
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class mul {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and cols of first matrix:");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        System.out.println("Enter rows and cols of second matrix:");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        // Check multiplication condition
        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        int a[][] = new int[r1][c1];
        int b[][] = new int[r2][c2];

        System.out.println("Enter first matrix:");
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter second matrix:");
        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++)
                b[i][j] = sc.nextInt();

        Multiplication obj = new Multiplication();
        obj.multiply(a, b, r1, c1, c2);
    }
}