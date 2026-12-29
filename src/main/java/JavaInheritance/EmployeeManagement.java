package JavaInheritance;

/*
 * Q2. Employee Management System
 * Employee is the superclass.
 * Manager, Developer and Intern are subclasses.
 * Each subclass has additional attributes and overrides displayDetails().
 */

class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    int teamSize;

    Manager(String name, int id, double salary, int teamSize) {
        super(name, id, salary);
        this.teamSize = teamSize;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Team Size: " + teamSize);
    }
}

class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, int id, double salary,
              String programmingLanguage) {
        super(name, id, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: "
                + programmingLanguage);
    }
}

class Intern extends Employee {
    int duration;

    Intern(String name, int id, double salary, int duration) {
        super(name, id, salary);
        this.duration = duration;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Internship Duration: "
                + duration + " months");
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Manager manager =
                new Manager("Aditi", 101, 80000, 5);

        Developer developer =
                new Developer("Bhavya", 102, 60000, "Java");

        Intern intern =
                new Intern("Swara", 103, 20000, 6);

        System.out.println("MANAGER DETAILS");
        manager.displayDetails();

        System.out.println("\nDEVELOPER DETAILS");
        developer.displayDetails();

        System.out.println("\nINTERN DETAILS");
        intern.displayDetails();
    }
}
