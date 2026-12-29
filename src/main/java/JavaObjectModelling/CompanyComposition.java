package JavaObjectModelling;

/*
 * Q3. Company and Departments - Composition
 * A Company owns its Departments.
 * Each Department contains Employees.
 * Removing the Company releases its owned objects.
 */

import java.util.ArrayList;

class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }
}

class Department {
    String departmentName;
    ArrayList<Employee> employees = new ArrayList<>();

    Department(String departmentName) {
        this.departmentName = departmentName;
    }

    // Employees are created and managed within the Department
    void addEmployee(String employeeName) {
        employees.add(new Employee(employeeName));
    }

    void displayEmployees() {
        System.out.println("\nDepartment: " + departmentName);

        for (Employee employee : employees) {
            System.out.println("Employee: " + employee.name);
        }
    }
}

class Company {
    String companyName;
    ArrayList<Department> departments = new ArrayList<>();

    Company(String companyName) {
        this.companyName = companyName;
    }

    // Departments are created and owned by the Company
    void addDepartment(String departmentName) {
        Department department = new Department(departmentName);
        departments.add(department);
    }

    void displayCompany() {
        System.out.println("Company: " + companyName);

        for (Department department : departments) {
            department.displayEmployees();
        }
    }

    // Removing owned departments and their employees
    void closeCompany() {
        departments.clear();
        System.out.println("\nCompany closed and departments removed.");
    }
}

public class CompanyComposition {
    public static void main(String[] args) {

        Company company = new Company("ABC Technologies");

        company.addDepartment("Development");
        company.addDepartment("Testing");

        // Adding employees to the respective departments
        company.departments.get(0).addEmployee("Aditi");
        company.departments.get(0).addEmployee("Bhavya");
        company.departments.get(1).addEmployee("Swara");

        company.displayCompany();

        // Removing all company-owned departments and employees
        company.closeCompany();
    }
}
