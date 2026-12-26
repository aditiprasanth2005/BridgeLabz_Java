package javaClassAndObject.Level_2;

/*
 * Question 1: Simulate Student Report
 * Create a Student class with name, rollNumber and marks.
 * Add methods to calculate the grade and display student details.
 * Hint: Use conditional statements to calculate the grade based on marks.
 */

class Student {

    String name;
    int rollNumber;
    double marks;

    char calculateGrade() {
        if (marks >= 90) {
            return 'A';
        } else if (marks >= 80) {
            return 'B';
        } else if (marks >= 70) {
            return 'C';
        } else if (marks >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        // Call for the method calculateGrade
        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentReport {

    public static void main(String[] args) {

        // Create a Student object.
        Student student1 = new Student();

        // Assign values to the student's attributes.
        student1.name = "Aditi";
        student1.rollNumber = 101;
        student1.marks = 92;

        // Display the student's report.
        student1.displayDetails();
    }
}