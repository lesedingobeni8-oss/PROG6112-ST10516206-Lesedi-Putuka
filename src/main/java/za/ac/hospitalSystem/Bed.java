package za.ac.hospitalSystem;

/**
 * Represents one of the 20 beds in the ward.
 */
public class Bed {
    private final String bedNumber;
    private String patientId;

    public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.patientId = null;
    }

    public String getBedNumber() { return bedNumber; }
    public String getPatientId() { return patientId; }

    public boolean isAvailable() {
        return patientId == null;
    }

    public void allocate(String patientId) {
        this.patientId = patientId;
    }

    public void release() {
        this.patientId = null;
    }

    public String toString() {
        if (isAvailable()) {
            return bedNumber + " - AVAILABLE";
        }
        return bedNumber + " - OCCUPIED by Patient " + patientId;
    }
}
