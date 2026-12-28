package JavaClassFundamentals.instanceVsClass;

/*
 * Q2. Online Course Management
 * Create a Course class with courseName, duration and fee.
 * Use a static instituteName shared by all courses.
 * Implement methods to display course details and update the institute name.
 */

class Course {
    String courseName;
    int duration;
    double fee;
    static String instituteName = "ABC Institute";

    Course(String name, int d, double f) {
        courseName = name;
        duration = d;
        fee = f;
    }

    void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Fee: " + fee);
        System.out.println("Institute: " + instituteName);
    }

    static void updateInstituteName(String newName) {
        instituteName = newName;
    }
}

public class OnlineCourseManagement {
    public static void main(String[] args) {

        Course c1 = new Course("Java", 4, 15000);
        Course c2 = new Course("Python", 3, 12000);

        c1.displayCourseDetails();
        c2.displayCourseDetails();

        Course.updateInstituteName("SRM Institute");

        System.out.println("\nAfter updating institute name:");

        c1.displayCourseDetails();
        c2.displayCourseDetails();
    }
}