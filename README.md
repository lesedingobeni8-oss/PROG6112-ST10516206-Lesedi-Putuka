# MediCare Hospital Patient Admission System

## Assignment coverage

This console-based Java application implements the requirements shown in the
PROG6112 Practical Assignment 1 scenario.

### Feature 1 – Patient Management
- Register a patient
- Search by Patient ID
- Update patient details
- Delete a patient
- Display all registered patients
- Prevent duplicate Patient IDs

### Feature 2 – Bed Management
- One ward containing exactly 20 beds
- Beds B01–B20 arranged as 4 rows x 5 columns
- Allocate beds only to inpatients
- Release beds
- Display complete ward layout
- Display available and occupied beds
- Prevent allocation to an occupied bed
- Prevent allocation when all beds are occupied

### Feature 3 – Reports
- Registered patient list
- Available beds
- Occupied beds
- Total registered patients
- Total occupied beds
- Ward occupancy percentage

### Feature 4 – Patient Categories
- PatientCategory enum: INPATIENT, OUTPATIENT, EMERGENCY
- Inpatient extends Patient
- Inpatient stores ward number and bed number
- Inpatient uses super() to initialise inherited attributes
- Inpatient overrides displayDetails()

### Feature 5 – Unit Testing
JUnit 5 tests cover:
- Register
- Search
- Update
- Delete
- Allocate bed
- Release bed
- Duplicate Patient IDs
- Occupied bed prevention
- Full ward prevention
- Sorting by surname

## How to run in NetBeans

1. Open NetBeans.
2. Select File > Open Project.
3. Select the `MediCareHospitalAdmissionSystem` folder.
4. Make sure Maven has loaded the project.
5. Right-click the project and choose Run.
6. Select `Main` as the main class if NetBeans asks.
7. To run the JUnit tests, right-click the project and select Test.

## Suggested test evidence

Take screenshots showing:
1. Main menu.
2. Successful patient registration.
3. Search result.
4. Updated patient.
5. Bed allocation.
6. Ward layout with an occupied bed.
7. Bed release.
8. Ward report and occupancy percentage.
9. JUnit tests passing.

## Important design note

The assignment states that all information is stored in memory while the program is
running, so this implementation does not use a database or file storage.
