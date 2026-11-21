import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Patient {
    private String fullName;
    private LocalDateTime dateOfBirth;
    private String injury;

    //Getters
    public String getFullName() {
        return fullName;
    }
    public String getInjury() {
        return injury;
    }
    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }
    //Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setInjury(String injury) {
        this.injury = injury;
    }
    public void setDateOfBirth(LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    public Patient(String fullName, LocalDateTime dateOfBirth, String injury) {
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.injury = injury;
    }
}