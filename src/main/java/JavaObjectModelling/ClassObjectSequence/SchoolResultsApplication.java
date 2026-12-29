package JavaObjectModelling.ClassObjectSequence;

/*
 * Q9. School Results Application
 * A Student has multiple Subject objects.
 * GradeCalculator calculates the student's average and grade.
 */

import java.util.ArrayList;

class Subject {
    String subjectName;
    int marks;

    Subject(String subjectName, int marks) {
        this.subjectName = subjectName;
        this.marks = marks;
    }
}

class Student {
    String studentName;
    ArrayList<Subject> subjects = new ArrayList<>();

    Student(String studentName) {
        this.studentName = studentName;
    }

    void addSubject(Subject subject) {
        subjects.add(subject);
    }
}

class GradeCalculator {

    // Calculate average marks of a student
    double calculateAverage(Student student) {
        int total = 0;

        for (Subject subject : student.subjects) {
            total += subject.marks;
        }

        if (student.subjects.isEmpty()) {
            return 0;
        }

        return (double) total / student.subjects.size();
    }

    // Determine grade based on average
    String calculateGrade(Student student) {
        double average = calculateAverage(student);

        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else {
            return "D";
        }
    }
}

public class SchoolResultsApplication {
    public static void main(String[] args) {

        Student student = new Student("John");

        Subject s1 = new Subject("Maths", 90);
        Subject s2 = new Subject("Science", 85);

        student.addSubject(s1);
        student.addSubject(s2);

        GradeCalculator calculator = new GradeCalculator();

        System.out.println("Student: " + student.studentName);
        System.out.println("Average: " +
                calculator.calculateAverage(student));
        System.out.println("Grade: " +
                calculator.calculateGrade(student));
    }
}
