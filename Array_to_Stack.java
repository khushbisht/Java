import java.util.Scanner;

class Array_to_Stack {
    int[] st;   // Array to store stack elements
    int cap;    // Maximum capacity of the stack
    int top;    // To point to the index of the topmost element of the stack

    // Parameterized constructor to initialize cap and top
    Array_to_Stack(int n) {
        if (n <= 50) {
            cap = n;
            top = -1; // Stack is empty initially
            st = new int[cap];  // Initialize the stack array
        } else {
            System.out.println("Capacity cannot exceed 50");
            cap = 50;
            top = -1;
            st = new int[cap];  // Initialize stack with maximum capacity 50
        }
    }

    // Method to push marks into the stack
    void pushmarks(int n) {
        if (top < cap - 1) {  // Check if stack is not full
            st[++top] = n;  // Increment top and add mark
        } else {
            System.out.println("Stack Overflow. Cannot add more marks.");
        }
    }

    // Method to pop marks from the stack
    int popmarks() {
        if (top >= 0) {  // Check if stack is not empty
            return st[top--];  // Return topmost element and decrement top
        } else {
            return -999;  // Return -999 if stack is empty
        }
    }

    // Method to display the stack elements
    void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(st[i]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the capacity of the stack (<=50): ");
        int n = sc.nextInt();  // Input for stack capacity
        Array_to_Stack stack = new Array_to_Stack(n);  // Create the stack

        // Push some marks into the stack
        stack.pushmarks(85);
        stack.pushmarks(90);
        stack.pushmarks(75);

        // Display stack elements
        stack.display();

        // Pop marks from the stack
        System.out.println("Popped marks: " + stack.popmarks());
        System.out.println("Popped marks: " + stack.popmarks());

        // Display stack elements after popping
        stack.display();
    }
}
