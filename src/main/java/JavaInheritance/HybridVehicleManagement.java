package JavaInheritance;

/*
 * Q11. Vehicle Management System with Hybrid Inheritance
 * HybridVehicle is the superclass.
 * HybridElectricVehicle and HybridPetrolVehicle extend it.
 * HybridPetrolVehicle implements the HybridRefuelable interface.
 */

class HybridVehicle {
    int maxSpeed;
    String model;

    HybridVehicle(int maxSpeed, String model) {
        this.maxSpeed = maxSpeed;
        this.model = model;
    }

    void displayDetails() {
        System.out.println("Model: " + model);
        System.out.println("Maximum Speed: " + maxSpeed);
    }
}

// Interface defining refuelling behaviour
interface HybridRefuelable {
    void refuel();
}

class HybridElectricVehicle extends HybridVehicle {

    HybridElectricVehicle(int maxSpeed, String model) {
        super(maxSpeed, model);
    }

    void charge() {
        System.out.println(model + " is charging.");
    }
}

class HybridPetrolVehicle extends HybridVehicle
        implements HybridRefuelable {

    HybridPetrolVehicle(int maxSpeed, String model) {
        super(maxSpeed, model);
    }

    @Override
    public void refuel() {
        System.out.println(model + " is refuelling.");
    }
}

public class HybridVehicleManagement {
    public static void main(String[] args) {

        HybridElectricVehicle electric =
                new HybridElectricVehicle(180, "Tesla Model 3");

        HybridPetrolVehicle petrol =
                new HybridPetrolVehicle(200, "Honda City");

        System.out.println("ELECTRIC VEHICLE");
        electric.displayDetails();
        electric.charge();

        System.out.println("\nPETROL VEHICLE");
        petrol.displayDetails();
        petrol.refuel();
    }
}
