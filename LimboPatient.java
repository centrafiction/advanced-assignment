

public class LimboPatient {
    private Patient patient;
    private String wing;

    public LimboPatient(Patient patient, String wing){
        this.patient = patient;
        this.wing = wing;
    }

    public Patient getPatient() {
        return patient;
    }
    public String getWing() {
        return wing;
    }
}