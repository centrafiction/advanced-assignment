import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

    /**
     * Returns the patient's date of birth
     * @return
     */
    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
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
    public Patient(String fullName, LocalDateTime dateOfBirth, String injury) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.injury = injury;
    }
}