package za.ac.hospitalSystem;

import java.util.List;
import java.util.Scanner;

/**
 *This is the menu for the MediCare Hospital Patient Admission System.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
     static final HospitalSystem hospital = new HospitalSystem();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("==============================================");
        System.out.println("  MEDICARE HOSPITAL PATIENT ADMISSION SYSTEM");
        System.out.println("==============================================");

        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> allocateBed();
                case 6 -> releaseBed();
                case 7 -> hospital.displayAllPatients();
                case 8 -> hospital.displayWardLayout();
                case 9 -> hospital.displayAvailableBeds();
                case 10 -> hospital.displayOccupiedBeds();
                case 11 -> hospital.displayReport();
                case 12 -> sortPatients();
                case 0 -> {
                    running = false;
                    System.out.println("Thank you for using the MediCare system.");
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Register new patient");
        System.out.println("2. Search for patient");
        System.out.println("3. Update patient details");
        System.out.println("4. Delete patient");
        System.out.println("5. Allocate bed to inpatient");
        System.out.println("6. Release inpatient bed");
        System.out.println("7. Display all registered patients");
        System.out.println("8. Display complete ward layout");
        System.out.println("9. Display available beds");
        System.out.println("10. Display occupied beds");
        System.out.println("11. Generate ward report");
        System.out.println("12. Sort patients");
        System.out.println("0. Exit");
        System.out.println("------------------------------------------");
    }

    private static void registerPatient() {
        System.out.println("\n--- REGISTER PATIENT ---");

        String id = readRequired("Patient ID: ");
        if (hospital.searchPatient(id) != null) {
            System.out.println("A patient with that ID already exists.");
            return;
        }

        String firstName = readRequired("First name: ");
        String lastName = readRequired("Last name: ");
        int age = readInt("Age: ");
        String gender = readRequired("Gender: ");
        String condition = readRequired("Medical condition: ");

        PatientCategory category = readCategory();

        Patient patient;
        if (category == PatientCategory.INPATIENT) {
            patient = new Inpatient(
                    id, firstName, lastName, age, gender, condition,
                    "Ward 1", null
            );
        } else {
            patient = new Patient(
                    id, firstName, lastName, age, gender, condition, category
            );
        }

        if (hospital.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Patient could not be registered.");
        }
    }

    private static PatientCategory readCategory() {
        while (true) {
            System.out.println("1. Inpatient");
            System.out.println("2. Outpatient");
            System.out.println("3. Emergency");

            int choice = readInt("Select category: ");

            switch (choice) {
                case 1 -> { return PatientCategory.INPATIENT; }
                case 2 -> { return PatientCategory.OUTPATIENT; }
                case 3 -> { return PatientCategory.EMERGENCY; }
                default -> System.out.println("Invalid category.");
            }
        }
    }

    private static void searchPatient() {
        String id = readRequired("Enter Patient ID: ");
        Patient patient = hospital.searchPatient(id);

        if (patient == null) {
            System.out.println("Patient not found.");
        } else {
            System.out.println("\n--- PATIENT FOUND ---");
            patient.displayDetails();
        }
    }

    private static void updatePatient() {
        String id = readRequired("Enter Patient ID to update: ");
        Patient patient = hospital.searchPatient(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Enter the new details.");
        String firstName = readRequired("First name: ");
        String lastName = readRequired("Last name: ");
        int age = readInt("Age: ");
        String gender = readRequired("Gender: ");
        String condition = readRequired("Medical condition: ");

        if (hospital.updatePatient(id, firstName, lastName, age, gender, condition)) {
            System.out.println("Patient details updated successfully.");
        } else {
            System.out.println("Patient details could not be updated.");
        }
    }

    private static void deletePatient() {
        String id = readRequired("Enter Patient ID to delete: ");

        if (hospital.deletePatient(id)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    private static void allocateBed() {
        String id = readRequired("Enter inpatient Patient ID: ");
        Patient patient = hospital.searchPatient(id);

        if (!(patient instanceof Inpatient)) {
            System.out.println("Only registered inpatients can be allocated a bed.");
            return;
        }

        if (hospital.getAvailableBedCount() == 0) {
            System.out.println("No beds are available. Allocation prevented.");
            return;
        }

        hospital.displayAvailableBeds();
        String bed = readRequired("Enter available bed number, e.g. B01: ");

        if (hospital.allocateBed(id, bed)) {
            System.out.println("Bed " + bed.toUpperCase() + " allocated successfully.");
        } else {
            System.out.println("Bed allocation failed. Check that the bed is available.");
        }
    }

    private static void releaseBed() {
        String id = readRequired("Enter inpatient Patient ID: ");

        if (hospital.releaseBed(id)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Bed could not be released.");
        }
    }

    private static void sortPatients() {
        System.out.println("\n1. Sort by surname");
        System.out.println("2. Sort by Patient ID");
        int choice = readInt("Choose sorting method: ");

        List<Patient> sorted;
        if (choice == 1) {
            sorted = hospital.getPatientsSortedBySurname();
        } else if (choice == 2) {
            sorted = hospital.getPatientsSortedById();
        } else {
            System.out.println("Invalid sorting choice.");
            return;
        }

        System.out.println("\n--- SORTED PATIENTS ---");
        if (sorted.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient patient : sorted) {
            System.out.println(patient);
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Please enter a positive number.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readRequired(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty.");
        }
    }
}
