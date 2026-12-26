
package javaClassAndObject.Level_1;

/*
 * Question 1: Employee Details
 * Create an Employee class with name, ID and salary attributes.
 * Create a method to display the employee details.
 * Hint: Use a class, object, attributes and a display method.
 */

class Employee {

    String name;
    int id;
    double salary;

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Salary: " + salary);
    }
}

public class EmployeeDetails {

    public static void main(String[] args) {

        // Create an Employee object.
        Employee employee1 = new Employee();

        // Assign values to the employee's attributes.
        employee1.name = "Aditi";
        employee1.id = 101;
        employee1.salary = 50000.0;

        // Call the method to display employee details.
        employee1.displayDetails();
    }
}
