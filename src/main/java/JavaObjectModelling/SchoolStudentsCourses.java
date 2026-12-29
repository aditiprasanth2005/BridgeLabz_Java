package JavaObjectModelling;

/*
 * Q4. School and Students with Courses
 * School aggregates Student objects.
 * Students and Courses have a many-to-many association.
 */

import java.util.ArrayList;

class Course {
    String courseName;
    ArrayList<Student> students = new ArrayList<>();

    Course(String courseName) {
        this.courseName = courseName;
    }

    // Add a student to the course
    void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    void displayStudents() {
        System.out.println("\nCourse: " + courseName);

        for (Student student : students) {
            System.out.println(student.name);
        }
    }
}

class Student {
    String name;
    ArrayList<Course> courses = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    // Student enrols in a course
    void enrollCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
        }
    }

    void viewCourses() {
        System.out.println("\nStudent: " + name);

        for (Course course : courses) {
            System.out.println(course.courseName);
        }
    }
}

class School {
    String schoolName;
    ArrayList<Student> students = new ArrayList<>();

    School(String schoolName) {
        this.schoolName = schoolName;
    }

    // Add an independently created student
    void addStudent(Student student) {
        students.add(student);
    }
}

public class SchoolStudentsCourses {
    public static void main(String[] args) {

        School school = new School("ABC School");

        // Students are created independently
        Student s1 = new Student("Aditi");
        Student s2 = new Student("Bhavya");

        Course c1 = new Course("Java");
        Course c2 = new Course("Python");

        // School aggregates students
        school.addStudent(s1);
        school.addStudent(s2);

        // Students enrol in multiple courses
        s1.enrollCourse(c1);
        s1.enrollCourse(c2);
        s2.enrollCourse(c1);

        // Displaying student-wise courses
        s1.viewCourses();
        s2.viewCourses();

        // Displaying course-wise students
        c1.displayStudents();
        c2.displayStudents();
    }
}