package JavaClassFundamentals.accessModifiers;

/*
 * Q4. Employee Records
 * Create an Employee class with public employeeID,
 * protected department and private salary.
 * Implement a public method to modify salary.
 * Create a Manager subclass to access employeeID and department.
 */

class Employee {
    public int employeeID;       // Accessible from anywhere
    protected String department; // Accessible within package and subclasses
    private double salary;       // Accessible only within Employee

    // Constructor to initialise employee details
    Employee(int id, String d, double s) {
        employeeID = id;
        department = d;
        salary = s;
    }

    // Setter to modify salary after checking that it is non-negative
    public void setSalary(double s) {
        if (s >= 0) {
            salary = s;
        }
    }

    // Getter to retrieve the private salary
    public double getSalary() {
        return salary;
    }
}

// Manager inherits Employee
class Manager extends Employee {

    // super() calls Employee constructor to initialise inherited attributes
    Manager(int id, String d, double s) {
        super(id, d, s);
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeID); // Accessing public variable
        System.out.println("Department: " + department);   // Accessing protected variable
        System.out.println("Salary: " + getSalary());      // Accessing private salary through getter
    }
}

public class EmployeeRecords {
    public static void main(String[] args) {

        // Creating a Manager object
        Manager m1 = new Manager(101, "CSE", 75000);

        m1.displayDetails(); // Displaying manager details

        m1.setSalary(85000); // Updating salary through setter

        System.out.println("Updated Salary: " + m1.getSalary()); // Displaying updated salary
    }
}