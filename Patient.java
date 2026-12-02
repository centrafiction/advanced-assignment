import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents a hospital patient containing personal information and triage information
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
     * @return The patient's full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Returns the patient's injury
     * @return The patient's injury
     */
    public String getInjury() {
        return injury;
    }

    /**
     * Returns the current status of the patient.
     * @return The patient's status.
     */
 
    public String getStatus() {
        return status;
    }


    /**
     * Returns the internal unique ID
     * @return The patient's internal ID.
     */
    public String getInternalID() {
        return internalID;
    }

    /**
     * Returns the patient's display ID
     * @return The patient's dashboard display ID.
     */
    public int getDisplayID() {
        return displayID;
    }

    /**
     * Returns the hospital wing the patient is assigned to
     * @return The patient's assigned hospital wing
     */
    public String getWing() {
        return wing;
    }

    /**
     * Returns the patient's date of birth
     * @return The patient's date and time of birth
     */

    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    /**
     * Returns the time when the patient arrived at the hospital.
     * @return The patient's ER arrival time.
     */
    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Returns the time when the patient's status was last updated.
     * @return The date and time of the last status update.
     */
    public LocalDateTime getStatusTime() {
        return statusTime;
    }

    /**
     * Calculates and returns the duration since the patient's status was last updated.
     * @return Time since last status update in seconds.
     */
    public long getStatusTiming(){
        LocalDateTime finishTime = LocalDateTime.now();

        return java.time.Duration.between(statusTime, finishTime).getSeconds();
    }

    /**
     * Calculates and returns the total duration in seconds the patient was in the ER.
     * @return Total time in seconds since patient arrived.
     */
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
     * Updates the patient's status and records the time of update
     * If the patient reahces a final outcome, record their completion time
     *
     * @param status The patient's new status
     */
    public void setStatus(String status) {
        this.status = status;
        this.statusTime = LocalDateTime.now();

        if(status.equals("Discharged") || status.equals("24-Hour Observation") || status.equals("Moved Wards")){
            this.completionTime = LocalDateTime.now();
        }
    }

    /**
     * Sets the wing location for the patient.
     * @param wing      The wing location to assign to the patient
     */
    public void setWing(String wing) {
        this.wing = wing;
    }


    /**
     * Starts tracking the patient's limbo time and increments the limbo entrant count.
     */
    public void startLimbo() {
        limboStartTime = LocalDateTime.now();
        limboEntrants++;
    }
    /**
     * Ends the current limbo period and adds the elapsed time to the total limbo time if limbo was started.
     */
 
    public void finishLimbo() {
        if(limboStartTime != null){
            totalLimboTime += java.time.Duration.between(limboStartTime, LocalDateTime.now()).getSeconds();
            limboStartTime = null;
        }
    }


    /**
     * Returns the total accumulated time the patient has spent in limbo in seconds.
     * @return Total limbo time in seconds.
     */
    public long getTotalLimboTime() {
        return totalLimboTime;
    }
 
    /**
     * Returns the number of times the patient has entered limbo.
     * @return The count of limbo entries.
     */
    public int getLimboEntrants() {
        return limboEntrants;
    }

    /**
     * Constructs a new Patient with the patient's full name, date of birth, and injury description, initializing status and identifiers.
     * @param fullName The patient's full name
     * @param dateOfBirth The patient's date of birth
     * @param injury The type of injury the patient has
     */
    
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