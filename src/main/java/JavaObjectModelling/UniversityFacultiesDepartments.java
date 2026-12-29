
package JavaObjectModelling;

/*
 * Q5. University with Faculties and Departments
 * University owns Departments through composition.
 * Faculty members are independently created and aggregated.
 */

import java.util.ArrayList;

class Faculty {
    String facultyName;

    Faculty(String facultyName) {
        this.facultyName = facultyName;
    }
}

class UniversityDepartment {
    String departmentName;

    UniversityDepartment(String departmentName) {
        this.departmentName = departmentName;
    }
}

class University {
    String universityName;

    // University owns and manages its departments
    ArrayList<UniversityDepartment> departments = new ArrayList<>();

    // Faculty members can exist independently
    ArrayList<Faculty> faculties = new ArrayList<>();

    University(String universityName) {
        this.universityName = universityName;
    }

    // Create a department within the university
    void addDepartment(String departmentName) {
        departments.add(new UniversityDepartment(departmentName));
    }

    // Add an existing faculty member
    void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    void displayDetails() {
        System.out.println("University: " + universityName);

        System.out.println("\nDepartments:");
        for (UniversityDepartment department : departments) {
            System.out.println(department.departmentName);
        }

        System.out.println("\nFaculty Members:");
        for (Faculty faculty : faculties) {
            System.out.println(faculty.facultyName);
        }
    }

    // Remove university-owned departments
    void closeUniversity() {
        departments.clear();
        faculties.clear();

        System.out.println("\nUniversity closed.");
    }
}

public class UniversityFacultiesDepartments {
    public static void main(String[] args) {

        University university = new University("SRM University");

        university.addDepartment("Computer Science");
        university.addDepartment("Electronics");

        Faculty f1 = new Faculty("Dr. Prasad");
        Faculty f2 = new Faculty("Dr. Kumar");

        university.addFaculty(f1);
        university.addFaculty(f2);

        university.displayDetails();

        university.closeUniversity();

        System.out.println("\nIndependent Faculty:");
        System.out.println(f1.facultyName);
        System.out.println(f2.facultyName);
    }
}