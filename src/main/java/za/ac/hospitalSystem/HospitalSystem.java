package za.ac.hospitalSystem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author LESEDI
 */
class HospitalSystem {

    private final List<Patient> patients;

    public HospitalSystem() {
        patients = new ArrayList<>();//(Oracle, 2024)
    }

    // Display all registered patients
    void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.println("\n===== ALL PATIENTS =====");

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    // Display ward layout
   void displayWardLayout() {

    System.out.println("\n===== WARD LAYOUT =====");

    for (int i = 1; i <= 20; i++) {

        System.out.printf("B%02d", i);

        // Move to the next row after every 5 beds
        if (i % 5 == 0) {
            System.out.println();
        } else {
            System.out.print("  ");
        }
    }

    }

    // Display available beds
    void displayAvailableBeds() {

    System.out.println("\n===== AVAILABLE BEDS =====");

    boolean found = false;

    for (int i = 1; i <= 20; i++) {

        String bedNumber = String.format("B%02d", i);
        boolean occupied = false;

        for (Patient patient : patients) {

            if (bedNumber.equalsIgnoreCase(patient.getBed())) {
                occupied = true;
                break;
            }
        }

        if (!occupied) {
            System.out.print(bedNumber + "  ");
            found = true;

            if (i % 5 == 0) {
                System.out.println();
            }
        }
    }

    if (!found) {
        System.out.println("No available beds.");
    }
}

    // Display occupied beds
    void displayOccupiedBeds() {
        System.out.println("\n===== OCCUPIED BEDS =====");

        boolean found = false;

        for (Patient patient : patients) {

            if (patient.getBed() != null
                    && !patient.getBed().isEmpty()) {

                System.out.println(
                        patient.getBed()
                        + " - "
                        + patient.getFirstName()
                        + " "
                        + patient.getLastName()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No beds are currently occupied.");
        }
    }

    // Display hospital report
    void displayReport() {
        System.out.println("\n===== HOSPITAL REPORT =====");

        System.out.println("Total Patients: " + getTotalPatients());
        System.out.println("Occupied Beds: " + getOccupiedBedCount());
        System.out.println("Available Beds: " + getAvailableBedCount());
    }

    // Search for patient by ID
    Patient searchPatient(String id) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(id)) {
                return patient;
            }
        }

        return null;
    }

    // Update patient details
    boolean updatePatient(
            String id,
            String firstName,
            String lastName,
            int age,
            String gender,
            String condition) {

        Patient patient = searchPatient(id);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(condition);

        return true;
    }

    // Delete patient
    boolean deletePatient(String id) {

        Patient patient = searchPatient(id);

        if (patient == null) {
            return false;
        }

        patients.remove(patient);
        return true;
    }

    // Count available beds
    int getAvailableBedCount() {

        return 20 - getOccupiedBedCount();
    }

    // Sort patients by ID
    List<Patient> getPatientsSortedById() {

        List<Patient> sortedPatients =
                new ArrayList<>(patients);

        sortedPatients.sort(
                Comparator.comparing(Patient::getPatientId)
        );

        return sortedPatients;
    }

    // Sort patients by surname
    List<Patient> getPatientsSortedBySurname() {

        List<Patient> sortedPatients =
                new ArrayList<>(patients);

        sortedPatients.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );

        return sortedPatients;
    }

    // Release a patient's bed
    boolean releaseBed(String id) {

        Patient patient = searchPatient(id);

        if (patient == null) {
            return false;
        }

        if (patient.getBed() == null
                || patient.getBed().isEmpty()) {

            return false;
        }

        patient.setBed("");

        return true;
    }

    // Allocate a bed to a patient
    boolean allocateBed(String id, String bed) {

        Patient patient = searchPatient(id);

        if (patient == null) {
            return false;
        }

        // Check if the bed already belongs to another patient
        for (Patient p : patients) {

            if (p.getBed() != null
                    && p.getBed().equalsIgnoreCase(bed)
                    && !p.getPatientId().equalsIgnoreCase(id)) {

                return false;
            }
        }

        patient.setBed(bed);

        return true;
    }

    // Register a new patient
    boolean registerPatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        // Prevent duplicate patient IDs
        if (searchPatient(patient.getPatientId()) != null) {
            return false;
        }

        patients.add(patient);

        return true;
    }

    // Return total number of patients
    short getTotalPatients() {

        return (short) patients.size();
    }

    // Return number of occupied beds
    short getOccupiedBedCount() {

        int count = 0;

        for (Patient patient : patients) {

            if (patient.getBed() != null
                    && !patient.getBed().isEmpty()) {

                count++;
            }
        }

        return (short) count;
    }

    
   
}