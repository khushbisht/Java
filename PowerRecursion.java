import java.util.Scanner;

public class PowerRecursion {
    // Recursive method to calculate a^b
    static int power(int a, int b) {
        if (b == 0) 
            return 1; // Base case: any number raised to power 0 is 1
        return a * power(a, b - 1); // Recursive case
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input base and exponent
        System.out.print("Enter base (a): ");
        int a = sc.nextInt();
        
        System.out.print("Enter exponent (b): ");
        int b = sc.nextInt();
        
        // Compute and display result
        System.out.println(a + "^" + b + " = " + power(a, b));
        
        sc.close();
    }
}
