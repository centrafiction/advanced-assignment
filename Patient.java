import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents a hospital patient containing
 * personal information and triage information
 *
 */
public class Patient {
    /**
     * The patients full name
     */
    private String fullName;
    /**
     * The patient's date and time of birth
     */
    private LocalDateTime dateOfBirth;
    /**
     * A description of the patient's injury
     */
    private String injury;

    private String wing;

    private String status;

    private static AtomicInteger counter = new AtomicInteger(1);

    private String internalID;
    private int displayID;

    private LocalDateTime limboStartTime;
    private long totalLimboTime;
    private int limboEntrants;

    private LocalDateTime arrivalTime;
    private LocalDateTime statusTime;
    private LocalDateTime completionTime;

    //Getters

    /**
     * Returns the patient's full name
     * @return
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Returns the patient's injury
     * @return
     */
    public String getInjury() {
        return injury;
    }

    public String getStatus() {
        return status;
    }

    public String getInternalID() {
        return internalID;
    }
    public int getDisplayID() {
        return displayID;
    }

    public String getWing() {
        return wing;
    }

    /**
     * Returns the patient's date of birth
     * @return
     */

    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }
    public LocalDateTime getStatusTime() {
        return statusTime;
    }
    public long getStatusTiming(){
        LocalDateTime finishTime = LocalDateTime.now();
        if(finishTime == null){
            finishTime = LocalDateTime.now();
        }

        return java.time.Duration.between(statusTime, finishTime).getSeconds();
    }
    public long getTotalTiming(){
        LocalDateTime finishTime = completionTime;

        if (finishTime == null) {
            finishTime = LocalDateTime.now();
        }
        return java.time.Duration.between(arrivalTime, finishTime).getSeconds();
    }

    //Setters

    /**
     * Updates the patient's full name
     * @param fullName
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Updates the patient's injury
     * @param injury
     */
    public void setInjury(String injury) {
        this.injury = injury;
    }

    /**
     * Updates the patient's date of birth
     * @param dateOfBirth
     */
    public void setDateOfBirth(LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    /**
     * Constructs a new {@code Patient} with the details
     *
     * @param fullName  The patient's full name
     * @param dateOfBirth   The patient's date of birth
     * @param injury    What type of injury the patient has

     */

    public void setStatus(String status) {
        this.status = status;
        this.statusTime = LocalDateTime.now();

        if(status.equals("Discharged") || status.equals("24-Hour Observation") || status.equals("Moved Wards")){
            this.completionTime = LocalDateTime.now();
        }
    }

    public void setWing(String wing) {
        this.wing = wing;
    }

    public void startLimbo() {
        limboStartTime = LocalDateTime.now();
        limboEntrants = counter.incrementAndGet();
    }
    public void finishLimbo() {
        if(limboStartTime != null){
            totalLimboTime += java.time.Duration.between(limboStartTime, LocalDateTime.now()).getSeconds();
            limboStartTime = null;
        }
    }

    public long getTotalLimboTime() {
        return totalLimboTime;
    }
    public int getLimboEntrants() {
        return limboEntrants;
    }

    public Patient(String fullName, LocalDateTime dateOfBirth, String injury) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.injury = injury;
        this.status = "Awaiting Triage";
        this.displayID = counter.getAndIncrement();
        this.internalID = UUID.randomUUID().toString().replace("-", "").toUpperCase();
        this.arrivalTime = LocalDateTime.now();
        this.statusTime = arrivalTime;
    }
}