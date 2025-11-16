import java.util.Scanner;

class Bill extends Detail {
    int n;  // Number of calls made
    double amt;  // Total amount to be calculated

    // Constructor to initialize the Bill object
    Bill(String n, String a, long no, double r, int cals) {
        super(n, a, no, r);  // Call the constructor of the superclass Detail
        this.n = cals;  // Set the number of calls made
        amt = 0;  // Initialize the amount to 0
    }

    // Method to calculate the total amount based on the number of calls
    void cal() {
        if (n < 101) {
            amt = rent;  // No extra charge for up to 100 calls
        } else if (n < 201) {
            amt += 0.6 * n + rent;  // Extra charge for 101 to 200 calls
        } else if (n < 301) {
            amt += 0.8 * n + rent;  // Extra charge for 201 to 300 calls
        } else if (n > 300) {
            amt += n + rent;  // Extra charge for more than 300 calls
        }
    }

    // Method to display the details of the bill
    void show() {
        super.show();  // Call the show method of the superclass Detail
        System.out.println("No. of calls made\tTotal amount to be paid");
        System.out.println(n + "\t\t" + amt);  // Print the number of calls and the calculated amount
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);  // Create a Scanner object for user input
        System.out.println("Input your name, address, telephone number, No. of calls made");

        // Create a new Bill object with user-provided details
        Bill b = new Bill(sc.nextLine(), sc.nextLine(), sc.nextLong(), 250, sc.nextInt());
        b.cal();  // Calculate the total amount based on the number of calls
        b.show();  // Display the bill details
        sc.close(); // Close the scanner
    }
}

class Detail {
    String name;  // Name of the person
    String address;  // Address of the person
    long telno;  // Telephone number
    double rent;  // Basic rental charge

    // Constructor to initialize the Detail object
    Detail(String n, String a, long no, double r) {
        name = n;  // Set the name
        address = a;  // Set the address
        telno = no;  // Set the telephone number
        rent = r;  // Set the rental charge
    }

    // Method to display the details of the person
    void show() {
        System.out.println("Name\tAddress\tTel No.\tRent");
        System.out.println(name + "\t" + address + "\t" + telno + "\t" + rent);  // Print the details
    }
}
