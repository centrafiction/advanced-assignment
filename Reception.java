import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class Reception {
    public static void main(String[] args) {
        BufferedReader patientFile;
        try {
            if (args.length == 1) {
                patientFile = new BufferedReader(new FileReader(args[0]));
            } else if (args.length == 0) {
                patientFile = new BufferedReader(new InputStreamReader(System.in));
            } else {
                System.err.println("Invalid arguments, Enter a Filename or No Arguments");
                return;
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
            return;
        }

        String s;

        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            while((s = patientFile.readLine()) != null){
                String[] patientDetails = s.split(",");
                String fullName = patientDetails[0].replace("\"", "").trim();
                String dateOfBirth = patientDetails[1].replace("\"", "").trim();
                String injury = patientDetails[2].replace("\"", "").trim();

                LocalDateTime dob = LocalDateTime.parse(dateOfBirth, formatter);

                Patient patient = new Patient(fullName, dob, injury);
            }
        }
        catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }
}