import java.util.Random;

/**
 *  Represents
 */
public class Investigation implements Runnable {

    private Patient patient;
    private ER er;
    private String wing;

    /**
     * Constructs an Investigation object with the Patient, Hospital wing and the ER server
     *
     * @param patient The Patient to associate with this Investigation
     * @param er The main ER server socket
     * @param wing The hospital wing the patient is in
     */
    public Investigation(Patient patient, ER er, String wing) {
        this.patient = patient;
        this.er = er;
        this.wing = wing;
    }

    @Override
    /**
     * Executes the investigation simulation for the patient, determining outcome and duration based on injury type and random chance.
     */
    public void run() {
        Random rand = new Random();
        int time = 0;
        String outcome = "";
        int chance = rand.nextInt(100);
        switch (patient.getInjury()) {
            case "Head Injury": {
                time = 60;
                outcome = "24-Hour Observation";
                break;
            }
            case "Chest Pain": {
                time = rand.nextInt(121) + 60;
                if(chance < 10){
                    outcome = "24-Hour Observation";
                } else if (chance < 20) {
                    outcome = "Moved Wards";
                }else {
                    outcome = "Discharged";
                }
                break;
            }
            case "Ankle Sprain": {
                time = rand.nextInt(121) + 120;
                if(chance < 20){
                    outcome = "Moved Wards";
                } else{
                    outcome = "Discharged";
                }
                break;
            }
            case "Fever": {
                time = 60;
                if(chance < 10){
                    outcome = "24-Hour Observation";
                }else {
                    outcome = "Discharged";
                }
                break;
            }
        }
        try{
            Thread.sleep(time * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println(patient.getFullName() + " -> " + outcome);
        er.finishInvestigation(patient, wing, outcome);
    }
}
