package javaClassAndObject.Level_1;

/*
 * Question 5: Handle Mobile Phone Details
 * Create a MobilePhone class with brand, model and price.
 * Add a method to display all the phone details.
 * Hint: Use a class, object, attributes and a display method.
 */

class MobilePhone {

    String brand;
    String model;
    double price;

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}

public class MobilePhoneDetails {

    public static void main(String[] args) {

        // Create a MobilePhone object.
        MobilePhone phone1 = new MobilePhone();

        // Assign values to the phone's attributes.
        phone1.brand = "Apple";
        phone1.model = "iPhone 16";
        phone1.price = 79900.0;

        // Display the mobile phone details.
        phone1.displayDetails();
    }
}