import java.util.Scanner;

class EqMat {
    int[][] a; // to store integer elements
    int m; // to store the number of rows
    int n; // to store the number of columns

    // Parameterized constructor to initialize the matrix dimensions
    EqMat(int mm, int nn) {
        m = mm;
        n = nn;
        a = new int[m][n]; // Initialize the matrix
    }

    // Method to enter elements in the array
    void readArray() {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = s.nextInt();
            }
        }
    }

    // Method to check if two matrices P and Q are equal
    static int check(EqMat P, EqMat Q) {
        if (P.m != Q.m || P.n != Q.n) {
            return 0; // If dimensions are not the same, matrices are not equal
        }

        // Compare each element
        for (int i = 0; i < P.m; i++) {
            for (int j = 0; j < P.n; j++) {
                if (P.a[i][j] != Q.a[i][j]) {
                    return 0; // If any element is different, matrices are not equal
                }
            }
        }
        return 1; // Matrices are equal
    }

    // Method to display the matrix elements
    void print() {
        System.out.println("Matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Main method to create objects and check if two matrices are equal
    public static void main(String[] args) {
        // Creating two matrices of 3x3 as an example
        EqMat matrix1 = new EqMat(3, 3);
        EqMat matrix2 = new EqMat(3, 3);

        // Reading elements for the first matrix
        System.out.println("Enter elements for Matrix 1:");
        matrix1.readArray();

        // Reading elements for the second matrix
        System.out.println("Enter elements for Matrix 2:");
        matrix2.readArray();

        // Displaying the matrices
        System.out.println("Matrix 1:");
        matrix1.print();
        System.out.println("Matrix 2:");
        matrix2.print();

        // Checking if the matrices are equal
        if (check(matrix1, matrix2) == 1) {
            System.out.println("The matrices are equal.");
        } else {
            System.out.println("The matrices are not equal.");
        }
    }
}
