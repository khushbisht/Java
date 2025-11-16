import java.util.*;

class FiboString {
    String x; // First string
    String y; // Second string
    String z; // Concatenation of the previous two strings
    int n; // Number of terms

    FiboString() {
        x = "a";
        y = "b";
        z = ""; // Initialize z as an empty string
    }

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        n = sc.nextInt();
    }

    void generate() {
        System.out.println("Fibonacci Strings:");
        System.out.println(x); // S0
        System.out.println(y); // S1

        for (int i = 2; i < n; i++) {
            z = x + y; // Concatenate the previous two strings
            System.out.println(z); // Print the current Fibonacci string
            x = y; // Update x to be the previous string y
            y = z; // Update y to be the current string z
        }
    }

    public static void main(String[] args) {
        FiboString fibo = new FiboString();
        fibo.accept();
        fibo.generate();
    }
}
