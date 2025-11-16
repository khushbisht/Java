import java.util.Arrays;
import java.util.Scanner;

public class SortSumBoundary {
    int R;
    int C;
    int[][] Mat;

    SortSumBoundary(int rows, int cols) {
        R = rows;
        C = cols;
        Mat = new int[R][C];
    }

    void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                Mat[i][j] = sc.nextInt();
            }
        }
    }

    void sort() {
        int[] flatArray = new int[R * C];
        int k = 0;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                flatArray[k++] = Mat[i][j];
            }
        }
        Arrays.sort(flatArray);

        k = 0;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                Mat[i][j] = flatArray[k++];
            }
        }
    }

    int sumBoundary() {
        int sum = 0;
        for (int i = 0; i < C; i++) {
            sum += Mat[0][i];        // Top row
            sum += Mat[R - 1][i];    // Bottom row
        }

        for (int i = 1; i < R - 1; i++) {
            sum += Mat[i][0];        // Left column
            sum += Mat[i][C - 1];    // Right column
        }

        return sum;
    }

    void display() {
        System.out.println("ORIGINAL MATRIX");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                System.out.print(Mat[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("SUM OF BOUNDARY ELEMENTS = " + sumBoundary());

        sort();

        System.out.println("SORTED MATRIX");
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                System.out.print(Mat[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("SUM OF BOUNDARY ELEMENTS = " + sumBoundary());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows (M): ");
        int M = sc.nextInt();
        System.out.println("Enter number of columns (N): ");
        int N = sc.nextInt();

        SortSumBoundary matrix = new SortSumBoundary(M, N);
        matrix.input();
        matrix.display();
    }
}
