package JavaClassFundamentals.instanceVsClass;

/*
 * Q3. Vehicle Registration
 * Create a Vehicle class with ownerName and vehicleType.
 * Use a static registrationFee shared by all vehicles.
 * Implement methods to display vehicle details and update the registration fee.
 */

class Vehicle {
    String ownerName;
    String vehicleType;
    static double registrationFee = 5000;

    Vehicle(String owner, String type) {
        ownerName = owner;
        vehicleType = type;
    }

    void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: " + registrationFee);
    }

    static void updateRegistrationFee(double newFee) {
        registrationFee = newFee;
    }
}

public class VehicleRegistration {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("Aditi", "Car");
        Vehicle v2 = new Vehicle("Prasanth", "Bike");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();

        Vehicle.updateRegistrationFee(7500);

        System.out.println("\nAfter updating registration fee:");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();
    }
}