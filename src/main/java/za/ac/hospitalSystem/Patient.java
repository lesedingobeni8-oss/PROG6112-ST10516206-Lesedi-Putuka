package za.ac.hospitalSystem;

/**
 * Base class containing common patient information.
 */
public class Patient {

    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;
    private String bed;

    public Patient(String patientId, String firstName, String lastName,
                   int age, String gender, String medicalCondition,
                   PatientCategory category) {

        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
        this.bed = "";
    }

    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public PatientCategory getCategory() {
        return category;
    }

    public String getBed() {
        return bed;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public void setBed(String bed) {
        this.bed = bed;
    }

    // Display patient information
    public void displayDetails() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Medical Condition: " + medicalCondition);
        System.out.println("Category: " + category);
        System.out.println("Bed: " +
                (bed == null || bed.isEmpty() ? "Not allocated" : bed));
    }

    @Override
    public String toString() {

        return patientId + " | "
                + firstName + " " + lastName
                + " | Age: " + age
                + " | Gender: " + gender
                + " | Condition: " + medicalCondition
                + " | Category: " + category
                + " | Bed: "
                + (bed == null || bed.isEmpty() ? "Not allocated" : bed);
    }
}