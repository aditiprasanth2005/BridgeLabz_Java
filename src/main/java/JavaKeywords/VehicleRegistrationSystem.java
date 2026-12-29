package JavaKeywords;

/*
 * Q6. Vehicle Registration System
 * Create a Vehicle class with registrationFee, ownerName,
 * vehicleType and registrationNumber.
 * Use static to maintain a common registration fee.
 * Use this to initialise vehicle details.
 * Use final for registrationNumber and instanceof to verify object type.
 */

class Vehicle {
    static double registrationFee = 5000; // Common fee for all vehicles

    String ownerName;
    String vehicleType;
    final String registrationNumber; // Unique and unchangeable identifier

    Vehicle(String ownerName, String vehicleType, String registrationNumber) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    // Static method to update common registration fee
    static void updateRegistrationFee(double newFee) {
        if (newFee >= 0) {
            registrationFee = newFee;
        }
    }

    // Display individual vehicle details
    void displayDetails() {
        System.out.println("Owner: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Registration Fee: " + registrationFee);
    }
}

public class VehicleRegistrationSystem {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("Aditi", "Car", "TN01AB1234");
        Vehicle v2 = new Vehicle("Prasanth", "Bike", "TN02CD5678");

        // Checking whether v1 is a Vehicle object
        if (v1 instanceof Vehicle) {
            v1.displayDetails();
        }

        System.out.println();

        if (v2 instanceof Vehicle) {
            v2.displayDetails();
        }

        // Updating the shared registration fee
        Vehicle.updateRegistrationFee(7500);

        System.out.println("\nAfter updating registration fee:");

        v1.displayDetails();
        v2.displayDetails();
    }
}