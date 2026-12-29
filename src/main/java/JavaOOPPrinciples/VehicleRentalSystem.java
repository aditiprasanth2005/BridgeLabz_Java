
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q3. Vehicle Rental System
 * Vehicle is an abstract class.
 * Car, Bike and Truck extend Vehicle.
 * Insurable is an interface.
 * Encapsulation protects vehicle and insurance details.
 */

abstract class Vehicle {
    private String vehicleNumber;
    private String type;
    private double rentalRate;

    Vehicle(String vehicleNumber, String type, double rentalRate) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.rentalRate = rentalRate;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getType() {
        return type;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    abstract double calculateRentalCost(int days);

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + type);
    }
}

interface Insurable {
    double calculateInsurance();
    String getInsuranceDetails();
}

class Car extends Vehicle implements Insurable {
    private String policyNumber;

    Car(String number, double rate, String policyNumber) {
        super(number, "Car", rate);
        this.policyNumber = policyNumber;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance() {
        return 1000;
    }

    @Override
    public String getInsuranceDetails() {
        return "Car insurance policy: " + policyNumber;
    }
}

class Bike extends Vehicle implements Insurable {
    private String policyNumber;

    Bike(String number, double rate, String policyNumber) {
        super(number, "Bike", rate);
        this.policyNumber = policyNumber;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance() {
        return 500;
    }

    @Override
    public String getInsuranceDetails() {
        return "Bike insurance policy: " + policyNumber;
    }
}

class Truck extends Vehicle implements Insurable {
    private String policyNumber;

    Truck(String number, double rate, String policyNumber) {
        super(number, "Truck", rate);
        this.policyNumber = policyNumber;
    }

    @Override
    double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance() {
        return 2000;
    }

    @Override
    public String getInsuranceDetails() {
        return "Truck insurance policy: " + policyNumber;
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {

        ArrayList<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Car("TN01AB1234", 2000, "CAR101"));
        vehicles.add(new Bike("TN02CD5678", 500, "BIKE102"));
        vehicles.add(new Truck("TN03EF9012", 4000, "TRUCK103"));

        int rentalDays = 3;

        // Process all vehicle types through a common reference
        for (Vehicle vehicle : vehicles) {

            vehicle.displayDetails();

            System.out.println("Rental Cost: "
                    + vehicle.calculateRentalCost(rentalDays));

            Insurable insurance = (Insurable) vehicle;

            System.out.println("Insurance Cost: "
                    + insurance.calculateInsurance());

            System.out.println(insurance.getInsuranceDetails());
            System.out.println("--------------------");
        }
    }
}
