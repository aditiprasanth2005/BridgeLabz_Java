package JavaClassFundamentals.javaConstructors;
/*
 * Q2. Circle Radius
 * Create a Circle class with default and parameterized constructors.
 * Hint: Use this() for constructor chaining.
 */
class Circle {
    double radius;
    Circle(){
        this(1.0); // Calls the parameterized constructor within the default constructor
    }
    Circle(double r){
        this.radius=r;
    }
}

public class CircleRadius {
    public static void main(String[] args){
        Circle c1 = new Circle();
        System.out.println("Default radius: " + c1.radius);
        Circle c2 = new Circle(5.0);
        System.out.println("Custom radius: " + c2.radius);
    }
}