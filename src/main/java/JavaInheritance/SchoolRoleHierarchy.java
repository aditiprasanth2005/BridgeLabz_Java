package JavaInheritance;

/*
 * Q9. School System with Different Roles
 * Person is the superclass.
 * Teacher, Student and Staff are subclasses.
 */

class SchoolPerson {
    String name;
    int age;

    SchoolPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayRole() {
        System.out.println("General Person");
    }
}

class Teacher extends SchoolPerson {
    String subject;

    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    void displayRole() {
        System.out.println("\nTeacher: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}

class SchoolStudent extends SchoolPerson {
    String grade;

    SchoolStudent(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    @Override
    void displayRole() {
        System.out.println("\nStudent: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}

class Staff extends SchoolPerson {
    String department;

    Staff(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    @Override
    void displayRole() {
        System.out.println("\nStaff: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }
}

public class SchoolRoleHierarchy {
    public static void main(String[] args) {

        SchoolPerson[] people = {
                new Teacher("Mr. Kumar", 35, "Mathematics"),
                new SchoolStudent("Aditi", 20, "College"),
                new Staff("Ravi", 30, "Administration")
        };

        for (SchoolPerson person : people) {
            person.displayRole();
        }
    }
}
