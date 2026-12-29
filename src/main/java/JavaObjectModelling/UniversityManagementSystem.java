package JavaObjectModelling;

/*
 * Q8. University Management System
 * Students enrol in Courses.
 * Professors teach Courses.
 * Association and aggregation demonstrate object relationships.
 */

import java.util.ArrayList;

class UniversityStudent {
    String studentName;
    ArrayList<UniversityCourse> courses = new ArrayList<>();

    UniversityStudent(String studentName) {
        this.studentName = studentName;
    }

    // Student enrols in a course
    void enrollCourse(UniversityCourse course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
        }

        System.out.println(studentName +
                " enrolled in " + course.courseName);
    }
}

class Professor {
    String professorName;

    Professor(String professorName) {
        this.professorName = professorName;
    }

    // Professor is assigned to teach a course
    void assignCourse(UniversityCourse course) {
        course.assignProfessor(this);

        System.out.println(professorName +
                " assigned to " + course.courseName);
    }
}

class UniversityCourse {
    String courseName;
    Professor professor;
    ArrayList<UniversityStudent> students = new ArrayList<>();

    UniversityCourse(String courseName) {
        this.courseName = courseName;
    }

    void addStudent(UniversityStudent student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    void assignProfessor(Professor professor) {
        this.professor = professor;
    }

    void displayDetails() {
        System.out.println("\nCourse: " + courseName);

        if (professor != null) {
            System.out.println("Professor: " +
                    professor.professorName);
        }

        System.out.println("Enrolled Students:");

        for (UniversityStudent student : students) {
            System.out.println(student.studentName);
        }
    }
}

class ManagementUniversity {
    String universityName;
    ArrayList<UniversityStudent> students = new ArrayList<>();
    ArrayList<Professor> professors = new ArrayList<>();
    ArrayList<UniversityCourse> courses = new ArrayList<>();

    ManagementUniversity(String universityName) {
        this.universityName = universityName;
    }

    void addStudent(UniversityStudent student) {
        students.add(student);
    }

    void addProfessor(Professor professor) {
        professors.add(professor);
    }

    void addCourse(UniversityCourse course) {
        courses.add(course);
    }
}

public class UniversityManagementSystem {
    public static void main(String[] args) {

        ManagementUniversity university =
                new ManagementUniversity("SRM University");

        UniversityStudent s1 = new UniversityStudent("Aditi");
        UniversityStudent s2 = new UniversityStudent("Bhavya");

        Professor p1 = new Professor("Dr. Kumar");

        UniversityCourse c1 = new UniversityCourse("Java");
        UniversityCourse c2 = new UniversityCourse("Python");

        university.addStudent(s1);
        university.addStudent(s2);
        university.addProfessor(p1);

        university.addCourse(c1);
        university.addCourse(c2);

        // Students enrol in courses
        s1.enrollCourse(c1);
        s1.enrollCourse(c2);
        s2.enrollCourse(c1);

        // Professor is assigned to courses
        p1.assignCourse(c1);
        p1.assignCourse(c2);

        // Displaying course details
        c1.displayDetails();
        c2.displayDetails();
    }
}