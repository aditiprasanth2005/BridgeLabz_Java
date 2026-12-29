
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q8. Ride-Hailing Application
 * Vehicle is an abstract class.
 * Car, Bike and Auto extend Vehicle.
 * GPS is an interface.
 * Polymorphism calculates fares for different vehicle types.
 */

abstract class RideVehicle {
    private String vehicleId;
    private String driverName;
    private double ratePerKm;

    RideVehicle(String vehicleId, String driverName,
                double ratePerKm) {

        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
    }

    // Getters
    public String getVehicleId() {
        return vehicleId;
    }

    public String getDriverName() {
        return driverName;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    abstract double calculateFare(double distance);

    void getVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Rate per KM: " + ratePerKm);
    }
}

interface RideGPS {
    String getCurrentLocation();
    void updateLocation(String location);
}

class RideCar extends RideVehicle implements RideGPS {
    private String location;

    RideCar(String id, String driver, double rate) {
        super(id, driver, rate);
        location = "Chennai";
    }

    @Override
    double calculateFare(double distance) {
        return getRatePerKm() * distance;
    }

    @Override
    public String getCurrentLocation() {
        return location;
    }

    @Override
    public void updateLocation(String location) {
        this.location = location;
    }
}

class RideBike extends RideVehicle implements RideGPS {
    private String location;

    RideBike(String id, String driver, double rate) {
        super(id, driver, rate);
        location = "Chennai";
    }

    @Override
    double calculateFare(double distance) {
        return getRatePerKm() * distance;
    }

    @Override
    public String getCurrentLocation() {
        return location;
    }

    @Override
    public void updateLocation(String location) {
        this.location = location;
    }
}

class RideAuto extends RideVehicle implements RideGPS {
    private String location;

    RideAuto(String id, String driver, double rate) {
        super(id, driver, rate);
        location = "Chennai";
    }

    @Override
    double calculateFare(double distance) {
        return getRatePerKm() * distance;
    }

    @Override
    public String getCurrentLocation() {
        return location;
    }

    @Override
    public void updateLocation(String location) {
        this.location = location;
    }
}

public class RideHailingApplication {
    public static void main(String[] args) {

        ArrayList<RideVehicle> vehicles = new ArrayList<>();

        vehicles.add(new RideCar("CAR101", "Kumar", 20));
        vehicles.add(new RideBike("BIKE102", "Ravi", 10));
        vehicles.add(new RideAuto("AUTO103", "Suresh", 15));

        double distance = 10;

        for (RideVehicle vehicle : vehicles) {

            vehicle.getVehicleDetails();

            System.out.println("Distance: " + distance + " KM");

            System.out.println("Calculated Fare: "
                    + vehicle.calculateFare(distance));

            RideGPS gps = (RideGPS) vehicle;

            System.out.println("Current Location: "
                    + gps.getCurrentLocation());

            gps.updateLocation("Anna Nagar");

            System.out.println("Updated Location: "
                    + gps.getCurrentLocation());

            System.out.println("--------------------");
        }
    }
}
