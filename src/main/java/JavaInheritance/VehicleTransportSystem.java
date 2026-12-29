
package JavaInheritance;

/*
 * Q3. Vehicle and Transport System
 * Vehicle is the superclass.
 * Car, Truck and Motorcycle are subclasses.
 * Polymorphism is demonstrated using a Vehicle array.
 */

class Vehicle {
    int maxSpeed;
    String fuelType;

    Vehicle(int maxSpeed, String fuelType) {
        this.maxSpeed = maxSpeed;
        this.fuelType = fuelType;
    }

    void displayInfo() {
        System.out.println("Maximum Speed: " + maxSpeed);
        System.out.println("Fuel Type: " + fuelType);
    }
}

class Car extends Vehicle {
    int seatCapacity;

    Car(int maxSpeed, String fuelType, int seatCapacity) {
        super(maxSpeed, fuelType);
        this.seatCapacity = seatCapacity;
    }

    @Override
    void displayInfo() {
        System.out.println("\nCar Details");
        super.displayInfo();
        System.out.println("Seat Capacity: " + seatCapacity);
    }
}

class Truck extends Vehicle {
    double loadCapacity;

    Truck(int maxSpeed, String fuelType, double loadCapacity) {
        super(maxSpeed, fuelType);
        this.loadCapacity = loadCapacity;
    }

    @Override
    void displayInfo() {
        System.out.println("\nTruck Details");
        super.displayInfo();
        System.out.println("Load Capacity: "
                + loadCapacity + " tonnes");
    }
}

class Motorcycle extends Vehicle {
    boolean hasGear;

    Motorcycle(int maxSpeed, String fuelType, boolean hasGear) {
        super(maxSpeed, fuelType);
        this.hasGear = hasGear;
    }

    @Override
    void displayInfo() {
        System.out.println("\nMotorcycle Details");
        super.displayInfo();
        System.out.println("Has Gear: " + hasGear);
    }
}

public class VehicleTransportSystem {
    public static void main(String[] args) {

        // Different child objects stored in a parent-type array
        Vehicle[] vehicles = {
                new Car(180, "Petrol", 5),
                new Truck(120, "Diesel", 15),
                new Motorcycle(150, "Petrol", true)
        };

        // Runtime polymorphism calls the appropriate displayInfo()
        for (Vehicle vehicle : vehicles) {
            vehicle.displayInfo();
        }
    }
}
