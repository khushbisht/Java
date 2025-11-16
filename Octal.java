import java.util.Scanner;

public class Octal {
    int R;
    int C;
    int[][] mat;
    int[] dec;

    Octal(int rows, int cols) {
        R = rows;
        C = cols;
        mat = new int[R][C];
        dec = new int[R];
    }

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the octal numbers for the matrix:");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                mat[i][j] = sc.nextInt();
                if (mat[i][j] > 7) {
                    System.out.println("Invalid octal number. Please enter a digit less than 8.");
                    j--;
                }
            }
        }
    }

    void compute() {
        for (int i = 0; i < R; i++) {
            int decimalValue = 0;
            for (int j = 0; j < C; j++) {
                decimalValue = decimalValue * 8 + mat[i][j];
            }
            dec[i] = decimalValue;
        }
    }

    void display() {
        System.out.println("FILLED MATRIX     DECIMAL EQUIVALENT");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println("       " + dec[i]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.println("Enter number of columns: ");
        int cols = sc.nextInt();

        Octal octalMatrix = new Octal(rows, cols);
        octalMatrix.input();
        octalMatrix.compute();
        octalMatrix.display();
    }
}
