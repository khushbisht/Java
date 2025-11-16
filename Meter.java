import java.util.*;

// Base Class Meter
public class Meter {
    long meternum;
    String name;
    double mcharge;
    long prRead;

    // Constructor to initialize data members
    Meter(long m, double ch, long p) {
        meternum = m;
        mcharge = ch;
        prRead = p;
        name = ""; // Initializing with an empty string
    }

    // Method to accept the name of the consumer
    void readname() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the consumer:");
        name = sc.nextLine();
    }

    // Main method can be placed here to allow Meter to run
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input for the electricity bill
        System.out.println("Enter meter number:");
        long meterNumber = sc.nextLong();
        System.out.println("Enter meter rental charge:");
        double rentalCharge = sc.nextDouble();
        System.out.println("Enter previous reading:");
        long previousReading = sc.nextLong();
        System.out.println("Enter current reading:");
        long currentReading = sc.nextLong();

        // Creating object of ElectricityBill and calling methods
        ElectricityBill obj = new ElectricityBill(currentReading, meterNumber, rentalCharge, previousReading);
        obj.readname();  // Accept the name of the consumer
        obj.calculations();  // Perform the calculations
        obj.dispbill();  // Display the bill
    }
}

// Derived Class ElectricityBill extends Meter
class ElectricityBill extends Meter {
    long crRead;
    double rate;
    double units;
    double amt;

    // Constructor to initialize data members
    ElectricityBill(long cr, long m, double ch, long p) {
        super(m, ch, p);  // Calling base class constructor
        crRead = cr;
        units = 0.0;
        amt = 0.0;
        rate = 3.50;  // Fixed rate per unit
    }

    // Method to calculate total units consumed and bill amount
    double calculations() {
        units = crRead - prRead;  // Calculate total units consumed
        amt = units * rate;       // Calculate total bill amount
        return amt;
    }

    // Method to display the bill
    void dispbill() {
        System.out.println("Meter\tName\tRental\tPrevious\tCurrent\tRate\tTotal\tBill");
        System.out.println("Number\t   \tCharge\tReading\tReading\tPer Unit\tUnits\tAmount");
        System.out.println(meternum + "\t" + name + "\t" + mcharge + "\t" + prRead + "\t" + crRead + "\t" + rate + "\t" + units + "\t" + amt);
    }
}
