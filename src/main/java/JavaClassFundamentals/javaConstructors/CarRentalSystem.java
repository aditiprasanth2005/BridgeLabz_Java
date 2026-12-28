package JavaClassFundamentals.javaConstructors;

/*
 * Q6. Car Rental System
 * Create a CarRental class with customerName, carModel and rentalDays.
 * Add a constructor to initialise rental details and a method to calculate total cost.
 */

class CarRental {
    String customerName;
    String carModel;
    int rentalDays;

    CarRental(String c, String m, int d) {
        customerName = c;
        carModel = m;
        rentalDays = d;
    }

    double calculateTotalCost(double ratePerDay) {
        return rentalDays * ratePerDay;
    }
}

public class CarRentalSystem {
    public static void main(String[] args) {

        CarRental c1 = new CarRental("Aditi", "BMW", 5);

        System.out.println("Customer Name: " + c1.customerName);
        System.out.println("Car Model: " + c1.carModel);
        System.out.println("Rental Days: " + c1.rentalDays);
        System.out.println("Total Cost: " + c1.calculateTotalCost(2500));
    }
}