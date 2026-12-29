package JavaKeywords;

/*
 * Q3. Employee Management System
 * Create an Employee class with companyName, name, id and designation.
 * Use static to maintain the total number of employees.
 * Use this to initialise employee details.
 * Use final for employee ID and instanceof to verify object type.
 */

class Employee {
    static String companyName = "ABC Technologies"; // Common company name
    static int totalEmployees = 0; // Shared employee counter

    String name;
    final int id; // Employee ID cannot be reassigned
    String designation;

    Employee(String name, int id, String designation) {
        this.name = name; // Assign parameter to instance variable
        this.id = id;
        this.designation = designation;
        totalEmployees++; // Increment counter for every new employee
    }

    // Static method to display total employees
    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    // Instance method to display employee details
    void displayDetails() {
        System.out.println("Company: " + companyName);
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Designation: " + designation);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {

        Employee e1 = new Employee("Aditi", 101, "Developer");
        Employee e2 = new Employee("Bhavya", 102, "Manager");

        // Checking whether e1 is an Employee object
        if (e1 instanceof Employee) {
            e1.displayDetails();
        }

        System.out.println();

        if (e2 instanceof Employee) {
            e2.displayDetails();
        }

        System.out.println();

        Employee.displayTotalEmployees(); // Display shared counter
    }
}