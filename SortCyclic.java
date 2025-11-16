import java.util.*;

public class SortCyclic {
    int arr[];
    int n;

    SortCyclic(int nn) {
        n = nn;
        arr = new int[n]; // Initialize the array
    }

    void inputsort() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int j = 1; j < n; j++) {
            int key = arr[j];
            int k = j - 1;
            while ((k > -1) && (arr[k] > key)) {
                arr[k + 1] = arr[k];
                k--;
            }
            arr[k + 1] = key;
        }
    }

    int[][] cyclicMatrix() {
        int[][] mat = new int[n][n];
        for (int i = 0; i < n; i++) {
            int start = i;
            for (int j = 0; j < n; j++) {
                mat[i][j] = arr[start % n];
                start++;
            }
        }
        return mat;
    }

    void display(int[][] mat) {
        System.out.println("Cyclic Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the matrix:");
        int size = sc.nextInt();
        SortCyclic o = new SortCyclic(size);
        o.inputsort();
        int[][] mat = o.cyclicMatrix();
        o.display(mat);
    }
}
