
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q1. Employee Management System
 * Employee is an abstract class.
 * FullTimeEmployee and PartTimeEmployee extend Employee.
 * Department is an interface.
 * Encapsulation protects employee details.
 */

abstract class Employee {
    private int employeeId;
    private String name;
    private double baseSalary;

    Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Setters with validation
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary >= 0) {
            this.baseSalary = baseSalary;
        }
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Calculated Salary: " + calculateSalary());
    }
}

// Interface for department-related behaviour
interface Department {
    void assignDepartment(String departmentName);
    String getDepartmentDetails();
}

class FullTimeEmployee extends Employee implements Department {
    private String departmentName;

    FullTimeEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return getBaseSalary();
    }

    @Override
    public void assignDepartment(String departmentName) {
        this.departmentName = departmentName;
    }

    @Override
    public String getDepartmentDetails() {
        return departmentName;
    }
}

class PartTimeEmployee extends Employee implements Department {
    private int workHours;
    private double hourlyRate;
    private String departmentName;

    PartTimeEmployee(int id, String name, int workHours,
                     double hourlyRate) {
        super(id, name, 0);
        this.workHours = workHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return workHours * hourlyRate;
    }

    @Override
    public void assignDepartment(String departmentName) {
        this.departmentName = departmentName;
    }

    @Override
    public String getDepartmentDetails() {
        return departmentName;
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        FullTimeEmployee e1 =
                new FullTimeEmployee(101, "Aditi", 50000);

        PartTimeEmployee e2 =
                new PartTimeEmployee(102, "Bhavya", 80, 300);

        e1.assignDepartment("Development");
        e2.assignDepartment("Testing");

        employees.add(e1);
        employees.add(e2);

        // Runtime polymorphism through Employee references
        for (Employee employee : employees) {
            employee.displayDetails();

            Department department = (Department) employee;
            System.out.println("Department: "
                    + department.getDepartmentDetails());

            System.out.println();
        }
    }
}
