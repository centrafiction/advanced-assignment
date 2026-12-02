/**
 * Represents a patient waiting to be admitted to a hospital wing
 */

public class LimboPatient {
    private Patient patient;
    private String wing;
    /**
     * Constructs a LimboPatient object with the Patient and hospital wing.
     *
     * @param patient The Patient to associate with this LimboPatient.
     * @param wing The hospital wing where the patient should go.
     */
    public LimboPatient(Patient patient, String wing){
        this.patient = patient;
        this.wing = wing;
    }

    /**
     * Returns the Patient associated with this patient in Limbo.
     *
     * @return The Patient object
     */
 
    public Patient getPatient() {
        return patient;
    }
    /**
     * Returns the hospital wing of this patient in Limbo.
     *
     * @return The name of the hospital wing
     */
    
    public String getWing() {
        return wing;
    }
}