
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q7. Hospital Patient Management
 * Patient is an abstract class.
 * InPatient and OutPatient extend Patient.
 * MedicalRecord is an interface.
 * Encapsulation protects patient information.
 */

abstract class Patient {
    private int patientId;
    private String name;
    private int age;

    Patient(int patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Getters
    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    abstract double calculateBill();

    void getPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Total Bill: " + calculateBill());
    }
}

interface MedicalRecord {
    void addRecord(String diagnosis);
    void viewRecords();
}

class InPatient extends Patient implements MedicalRecord {
    private double roomCharges;
    private double treatmentCharges;
    private String diagnosis;

    InPatient(int id, String name, int age,
              double roomCharges, double treatmentCharges) {

        super(id, name, age);
        this.roomCharges = roomCharges;
        this.treatmentCharges = treatmentCharges;
    }

    @Override
    double calculateBill() {
        return roomCharges + treatmentCharges;
    }

    @Override
    public void addRecord(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public void viewRecords() {
        System.out.println("Diagnosis: " + diagnosis);
    }
}

class OutPatient extends Patient implements MedicalRecord {
    private double consultationFee;
    private double medicineCharges;
    private String diagnosis;

    OutPatient(int id, String name, int age,
               double consultationFee, double medicineCharges) {

        super(id, name, age);
        this.consultationFee = consultationFee;
        this.medicineCharges = medicineCharges;
    }

    @Override
    double calculateBill() {
        return consultationFee + medicineCharges;
    }

    @Override
    public void addRecord(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public void viewRecords() {
        System.out.println("Diagnosis: " + diagnosis);
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<>();

        InPatient p1 =
                new InPatient(101, "Aditi", 20, 5000, 3000);

        OutPatient p2 =
                new OutPatient(102, "Bhavya", 21, 500, 1000);

        p1.addRecord("Fever");
        p2.addRecord("Cold");

        patients.add(p1);
        patients.add(p2);

        // Process different patient types polymorphically
        for (Patient patient : patients) {

            patient.getPatientDetails();

            MedicalRecord record = (MedicalRecord) patient;
            record.viewRecords();

            System.out.println("--------------------");
        }
    }
}
