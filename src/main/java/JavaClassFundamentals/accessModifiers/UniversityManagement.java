package JavaClassFundamentals.accessModifiers;

/*
 * Q1. University Management System
 * Create a Student class with public rollNumber,
 * protected name and private CGPA.
 * Use public methods to access and modify CGPA.
 * Create a PostgraduateStudent subclass to demonstrate protected access.
 */

class Student {
    public int rollNumber;       // Accessible from anywhere
    protected String name;      // Accessible within the package and subclasses
    private double cgpa;        // Accessible only within Student class

    // Constructor to initialise student details
    Student(int r, String n, double c) {
        rollNumber = r;
        name = n;
        cgpa = c;
    }

    // Getter method to retrieve the private CGPA
    public double getCgpa() {
        return cgpa;
    }

    // Setter method to update CGPA with validation
    public void setCgpa(double c) {
        if (c >= 0 && c <= 10) {
            cgpa = c;
        }
    }
}

// PostgraduateStudent inherits the properties and methods of Student
class PostgraduateStudent extends Student {

    // super() calls the constructor of the parent class Student
    PostgraduateStudent(int r, String n, double c) {
        super(r, n, c);
    }

    void displayDetails() {
        System.out.println("Roll Number: " + rollNumber); // Accessing public variable
        System.out.println("Name: " + name);               // Accessing protected variable
        System.out.println("CGPA: " + getCgpa());          // Accessing private CGPA through getter
    }
}

public class UniversityManagement {
    public static void main(String[] args) {

        // Creating a PostgraduateStudent object with initial details
        PostgraduateStudent s1 = new PostgraduateStudent(101, "Aditi", 9.1);

        s1.displayDetails(); // Calling method to display student details

        s1.setCgpa(9.5); // Updating CGPA using setter

        System.out.println("Updated CGPA: " + s1.getCgpa()); // Retrieving updated CGPA
    }
}