import java.util.Scanner;

class Register {
    String[] stud;   // Array to store the names of students
    int cap;          // Maximum capacity of the register
    int top;          // Index to point to the top end of the register

    // Constructor to initialize the register with the given capacity
    Register(int max) {
        cap = max;
        top = 0;  // Register is empty initially
        stud = new String[cap];  // Create the string array with the given capacity
    }

    // Method to add names to the register
    void push(String n) {
        if (top < cap) {
            stud[top++] = n;  // Add the name at the top and increment the top pointer
        } else {
            System.out.println("OVERFLOW. Cannot add more names.");
        }
    }

    // Method to remove and return the topmost name from the register
    String pop() {
        if (top > 0) {
            return stud[--top];  // Return the topmost name and decrement the top pointer
        } else {
            return "$$";  // Return "$$" if the register is empty
        }
    }

    // Method to display all the names in the register
    void display() {
        if (top == 0) {
            System.out.println("The register is empty.");
        } else {
            System.out.println("Names in the register:");
            for (int i = top - 1; i >= 0; i--) {
                System.out.println(stud[i]);  // Print names starting from the top
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the maximum capacity of the register: ");
        int max = sc.nextInt();  // Input the capacity of the register
        sc.nextLine();  // Consume the newline character left by nextInt()

        Register reg = new Register(max);  // Create the register

        // Adding names to the register
        reg.push("John");
        reg.push("Alice");
        reg.push("Bob");

        // Display all names in the register
        reg.display();

        // Removing names from the register
        System.out.println("Popped name: " + reg.pop());
        System.out.println("Popped name: " + reg.pop());

        // Display names in the register after popping
        reg.display();
    }
}
