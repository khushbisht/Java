import java.util.*;

class SortCyclicMatrix {
    int[] arr; // Array to store the elements
    int n; // Size of the array
    
    // Parameterized constructor to initialize the data member
    SortCyclicMatrix(int nn) {
        n = nn;
        arr = new int[n]; // Initialize the array with size n
    }
    
    // Method to accept input for the array and sort it using Selection Sort
    void inputSort() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt(); // Taking input for the array
        }
        
        // Sorting the array using Selection Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    // Swap the elements
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
    
    // Method to create the cyclic matrix
    int[][] cyclicMatrix() {
        int[][] mat = new int[n][n]; // Matrix to store the result
        
        // Fill the matrix with cyclic rotations of the sorted array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = arr[(i + j) % n]; // Cyclic rotation
            }
        }
        
        return mat; // Return the matrix
    }
    
    // Method to display the matrix
    void display(int[][] mat) {
        System.out.println("Cyclic Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println(); // Move to the next line after each row
        }
    }
    
    public static void main(String[] args) {
        // Create an object of SortCyclicMatrix with the size of the array
        SortCyclicMatrix obj = new SortCyclicMatrix(4);
        
        // Accept input, sort the array and generate the cyclic matrix
        obj.inputSort();
        
        // Generate the matrix
        int[][] mat = obj.cyclicMatrix();
        
        // Display the cyclic matrix
        obj.display(mat);
    }
}
