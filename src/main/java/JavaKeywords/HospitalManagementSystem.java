package JavaKeywords;

/*
 * Q7. Hospital Management System
 * Create a Patient class with hospitalName, name, age,
 * ailment and patientID.
 * Use static to maintain hospital name and total patients.
 * Use this to initialise patient details.
 * Use final for patientID and instanceof to verify object type.
 */

class Patient {
    static String hospitalName = "Apollo Hospital"; // Shared hospital name
    static int totalPatients = 0; // Shared patient counter

    String name;
    int age;
    String ailment;
    final int patientID; // Unique and unchangeable patient ID

    Patient(String name, int age, String ailment, int patientID) {
        this.name = name;
        this.age = age;
        this.ailment = ailment;
        this.patientID = patientID;
        totalPatients++; // Increment counter whenever a patient is created
    }

    // Static method to display total admitted patients
    static void getTotalPatients() {
        System.out.println("Total Patients: " + totalPatients);
    }

    // Instance method to display patient details
    void displayDetails() {
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Ailment: " + ailment);
        System.out.println("Patient ID: " + patientID);
    }
}

public class HospitalManagementSystem {
    public static void main(String[] args) {

        Patient p1 = new Patient("Aditi", 21, "Fever", 101);
        Patient p2 = new Patient("Bhavya", 22, "Cold", 102);

        // Checking whether p1 is a Patient object
        if (p1 instanceof Patient) {
            p1.displayDetails();
        }

        System.out.println();

        if (p2 instanceof Patient) {
            p2.displayDetails();
        }

        System.out.println();

        Patient.getTotalPatients(); // Display total patient count
    }
}