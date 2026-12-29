package JavaKeywords;

/*
 * Q5. University Student Management
 * Create a Student class with universityName, name, rollNumber and grade.
 * Use static to maintain the university name and student count.
 * Use this to initialise student details.
 * Use final for rollNumber and instanceof to verify object type.
 */

class Student {
    static String universityName = "SRM Institute"; // Shared university name
    static int totalStudents = 0; // Shared student counter

    String name;
    final int rollNumber; // Roll number cannot be reassigned
    double grade;

    Student(String name, int rollNumber, double grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        totalStudents++; // Increment student count
    }

    // Static method to display total students
    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    // Instance method to update an individual student's grade
    void updateGrade(double grade) {
        this.grade = grade;
    }

    // Display student details
    void displayDetails() {
        System.out.println("University: " + universityName);
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Grade: " + grade);
    }
}

public class UniversityStudentManagement {
    public static void main(String[] args) {

        Student s1 = new Student("Aditi", 101, 9.1);
        Student s2 = new Student("Bhavya", 102, 8.9);

        // Verify object type before displaying details
        if (s1 instanceof Student) {
            s1.displayDetails();
        }

        System.out.println();

        if (s2 instanceof Student) {
            s2.displayDetails();
        }

        // Updating an individual student's grade
        s1.updateGrade(9.5);

        System.out.println("\nUpdated Student Grade: " + s1.grade);

        Student.displayTotalStudents();
    }
}