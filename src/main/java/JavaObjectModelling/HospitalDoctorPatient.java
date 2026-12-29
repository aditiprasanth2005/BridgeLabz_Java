package JavaObjectModelling;

/*
 * Q6. Hospital, Doctors and Patients
 * A Hospital contains Doctors and Patients.
 * Doctors and Patients have a many-to-many association.
 * The consult() method demonstrates object communication.
 */

import java.util.ArrayList;

class Patient {
    String patientName;
    ArrayList<Doctor> doctors = new ArrayList<>();

    Patient(String patientName) {
        this.patientName = patientName;
    }
}

class Doctor {
    String doctorName;
    String specialization;
    ArrayList<Patient> patients = new ArrayList<>();

    Doctor(String doctorName, String specialization) {
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    // Doctor consults a patient and establishes the association
    void consult(Patient patient) {
        if (!patients.contains(patient)) {
            patients.add(patient);
            patient.doctors.add(this);
        }

        System.out.println(doctorName + " is consulting " +
                patient.patientName);
    }
}

class Hospital {
    String hospitalName;
    ArrayList<Doctor> doctors = new ArrayList<>();
    ArrayList<Patient> patients = new ArrayList<>();

    Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    void addPatient(Patient patient) {
        patients.add(patient);
    }

    void displayDetails() {
        System.out.println("\nHospital: " + hospitalName);

        System.out.println("\nDoctors:");
        for (Doctor doctor : doctors) {
            System.out.println(doctor.doctorName +
                    " - " + doctor.specialization);
        }

        System.out.println("\nPatients:");
        for (Patient patient : patients) {
            System.out.println(patient.patientName);
        }
    }
}

public class HospitalDoctorPatient {
    public static void main(String[] args) {

        Hospital hospital = new Hospital("Apollo Hospital");

        Doctor d1 = new Doctor("Dr. Kumar", "Cardiologist");
        Doctor d2 = new Doctor("Dr. Priya", "Dermatologist");

        Patient p1 = new Patient("Aditi");
        Patient p2 = new Patient("Bhavya");

        hospital.addDoctor(d1);
        hospital.addDoctor(d2);

        hospital.addPatient(p1);
        hospital.addPatient(p2);

        // Multiple doctors can consult the same patient
        d1.consult(p1);
        d2.consult(p1);
        d1.consult(p2);

        hospital.displayDetails();
    }
}
