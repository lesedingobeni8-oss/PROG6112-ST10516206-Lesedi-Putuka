package za.ac.hospitalSystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for HospitalSystem.
 *
 * @author LESEDI
 */
public class HospitalSystemTest {

    private HospitalSystem hospital;

    @BeforeEach
    void setUp() {
        hospital = new HospitalSystem();
    }

    private Patient createPatient(
            String id,
            String firstName,
            String lastName,
            PatientCategory category) {

        return new Patient(
                id,
                firstName,
                lastName,
                25,
                "Male",
                "General",
                category
        );
    }

    @Test
    void shouldRegisterPatient() {

        Patient patient = createPatient(
                "P001",
                "John",
                "Smith",
                PatientCategory.INPATIENT
        );

        assertTrue(hospital.registerPatient(patient));
        assertEquals(1, hospital.getTotalPatients());
        assertNotNull(hospital.searchPatient("P001"));
    }

    @Test
    void shouldPreventDuplicatePatientRegistration() {

        Patient patient1 = createPatient(
                "P001",
                "John",
                "Smith",
                PatientCategory.INPATIENT
        );

        Patient patient2 = createPatient(
                "P001",
                "Peter",
                "Jones",
                PatientCategory.OUTPATIENT
        );

        assertTrue(hospital.registerPatient(patient1));
        assertFalse(hospital.registerPatient(patient2));

        assertEquals(1, hospital.getTotalPatients());
    }

    @Test
    void shouldSearchPatientById() {

        Patient patient = createPatient(
                "P002",
                "Mary",
                "Johnson",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        Patient result = hospital.searchPatient("P002");

        assertNotNull(result);
        assertEquals("P002", result.getPatientId());
        assertEquals("Mary", result.getFirstName());
        assertEquals("Johnson", result.getLastName());
    }

    @Test
    void shouldReturnNullWhenPatientDoesNotExist() {

        assertNull(hospital.searchPatient("P999"));
    }

    @Test
    void shouldAllocateBedToPatient() {

        Patient patient = createPatient(
                "P003",
                "David",
                "Brown",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.allocateBed("P003", "B01"));

        assertEquals("B01", patient.getBed());
        assertEquals(1, hospital.getOccupiedBedCount());
        assertEquals(19, hospital.getAvailableBedCount());
    }

    @Test
    void shouldPreventAllocatingOccupiedBed() {

        Patient patient1 = createPatient(
                "P004",
                "James",
                "Miller",
                PatientCategory.INPATIENT
        );

        Patient patient2 = createPatient(
                "P005",
                "Sarah",
                "Wilson",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        assertTrue(hospital.allocateBed("P004", "B03"));

        assertFalse(hospital.allocateBed("P005", "B03"));

        assertEquals("B03", patient1.getBed());
        assertEquals("", patient2.getBed());

        assertEquals(1, hospital.getOccupiedBedCount());
    }

    @Test
    void shouldReleasePatientBed() {

        Patient patient = createPatient(
                "P006",
                "Robert",
                "Taylor",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.allocateBed("P006", "B04"));
        assertEquals("B04", patient.getBed());

        assertTrue(hospital.releaseBed("P006"));

        assertEquals("", patient.getBed());
        assertEquals(0, hospital.getOccupiedBedCount());
        assertEquals(20, hospital.getAvailableBedCount());
    }

    @Test
    void shouldNotReleaseBedForUnknownPatient() {

        assertFalse(hospital.releaseBed("P999"));
    }

    @Test
    void shouldUpdatePatient() {

        Patient patient = createPatient(
                "P007",
                "Michael",
                "Davis",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.updatePatient(
                "P007",
                "Michael",
                "Johnson",
                30,
                "Male",
                "Flu"
        ));

        Patient updated = hospital.searchPatient("P007");

        assertNotNull(updated);
        assertEquals("Michael", updated.getFirstName());
        assertEquals("Johnson", updated.getLastName());
        assertEquals(30, updated.getAge());
        assertEquals("Male", updated.getGender());
        assertEquals("Flu", updated.getMedicalCondition());
    }

    @Test
    void shouldNotUpdateUnknownPatient() {

        assertFalse(hospital.updatePatient(
                "P999",
                "John",
                "Smith",
                40,
                "Male",
                "Flu"
        ));
    }

    @Test
    void shouldDeletePatient() {

        Patient patient = createPatient(
                "P008",
                "Linda",
                "Anderson",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        assertEquals(1, hospital.getTotalPatients());

        assertTrue(hospital.deletePatient("P008"));

        assertEquals(0, hospital.getTotalPatients());
        assertNull(hospital.searchPatient("P008"));
    }

    @Test
    void shouldNotDeleteUnknownPatient() {

        assertFalse(hospital.deletePatient("P999"));
    }

    @Test
    void shouldSortPatientsById() {

        Patient patient1 = createPatient(
                "P003",
                "John",
                "Smith",
                PatientCategory.INPATIENT
        );

        Patient patient2 = createPatient(
                "P001",
                "Mary",
                "Jones",
                PatientCategory.OUTPATIENT
        );

        Patient patient3 = createPatient(
                "P002",
                "Peter",
                "Brown",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);
        hospital.registerPatient(patient3);

        List<Patient> sorted = hospital.getPatientsSortedById();

        assertEquals("P001", sorted.get(0).getPatientId());
        assertEquals("P002", sorted.get(1).getPatientId());
        assertEquals("P003", sorted.get(2).getPatientId());
    }

    @Test
    void shouldSortPatientsBySurname() {

        Patient patient1 = createPatient(
                "P001",
                "John",
                "Zulu",
                PatientCategory.INPATIENT
        );

        Patient patient2 = createPatient(
                "P002",
                "Mary",
                "Adams",
                PatientCategory.OUTPATIENT
        );

        Patient patient3 = createPatient(
                "P003",
                "Peter",
                "Brown",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);
        hospital.registerPatient(patient3);

        List<Patient> sorted =
                hospital.getPatientsSortedBySurname();

        assertEquals("Adams", sorted.get(0).getLastName());
        assertEquals("Brown", sorted.get(1).getLastName());
        assertEquals("Zulu", sorted.get(2).getLastName());
    }

    @Test
    void shouldCountOccupiedAndAvailableBeds() {

        Patient patient1 = createPatient(
                "P009",
                "John",
                "Smith",
                PatientCategory.INPATIENT
        );

        Patient patient2 = createPatient(
                "P010",
                "Mary",
                "Jones",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        assertTrue(hospital.allocateBed("P009", "B01"));
        assertTrue(hospital.allocateBed("P010", "B02"));

        assertEquals(2, hospital.getOccupiedBedCount());
        assertEquals(18, hospital.getAvailableBedCount());
    }

    @Test
    void shouldNotAllocateBedToUnknownPatient() {

        assertFalse(hospital.allocateBed("P999", "B01"));
    }

    @Test
    void shouldNotReleaseUnallocatedBed() {

        Patient patient = createPatient(
                "P011",
                "Thomas",
                "Green",
                PatientCategory.INPATIENT
        );

        hospital.registerPatient(patient);

        assertEquals("", patient.getBed());
        assertFalse(hospital.releaseBed("P011"));
    }

    @Test
    void shouldPreventBedAllocationWhenAllBedsAreOccupied() {

        for (int i = 1; i <= 20; i++) {

            String patientId = String.format("P%03d", i);
            String bedNumber = String.format("B%02d", i);

            Patient patient = createPatient(
                    patientId,
                    "Patient",
                    "Number" + i,
                    PatientCategory.INPATIENT
            );

            assertTrue(hospital.registerPatient(patient));
            assertTrue(hospital.allocateBed(patientId, bedNumber));
        }

        assertEquals(20, hospital.getOccupiedBedCount());
        assertEquals(0, hospital.getAvailableBedCount());

        Patient extraPatient = createPatient(
                "P021",
                "Extra",
                "Patient",
                PatientCategory.INPATIENT
        );

        assertTrue(hospital.registerPatient(extraPatient));

        assertFalse(hospital.allocateBed("P021", "B01"));
        assertEquals("", extraPatient.getBed());

        assertEquals(20, hospital.getOccupiedBedCount());
        assertEquals(0, hospital.getAvailableBedCount());
    }
}