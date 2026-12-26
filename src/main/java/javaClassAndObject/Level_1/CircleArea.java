package javaClassAndObject.Level_1;

/*
 * Question 2: Compute Area of a Circle
 * Create a Circle class with a radius attribute.
 * Add methods to calculate and display the area and circumference.
 * Hint: Use Math.PI and the formulas for area and circumference.
 */

class Circle {

    double radius;

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    void displayDetails() {
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + calculateArea());
        System.out.println("Circumference: " + calculateCircumference());
    }
}

public class CircleArea {

    public static void main(String[] args) {

        // Create a Circle object.
        Circle circle1 = new Circle();

        // Assign a value to the radius.
        circle1.radius = 5.0;

        // Display the circle's details.
        circle1.displayDetails();
    }
}
