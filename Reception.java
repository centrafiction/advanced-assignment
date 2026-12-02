import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.net.Socket;

/**
 * Represents a Reception client that sends patient information
 *  to the ER server to get Triaged
 */

public class Reception {
    /**
     * The port used to connect to the server
     */
    private static final int port = 8888;

    /**
     * Client connects to the ER server and sends patient information
     * received through either the terminal or reading a file
     *
     * @param args A filename containing patient information or
     *             if no arguments are provided,
     *             patient information is read from the terminal
     */
    public static void main(String[] args) {
        BufferedReader patientFile;
        Socket socket;
        PrintWriter out;

        try {
            socket = new Socket("localhost", port);
            out = new PrintWriter(socket.getOutputStream(), true);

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

                if(s.trim().isEmpty()){
                    continue;
                }
                String[] patientDetails = s.split(",");
                String fullName = patientDetails[0].replace("\"", "").trim();
                String dateOfBirth = patientDetails[1].replace("\"", "").trim();
                String injury = patientDetails[2].replace("\"", "").trim();

                LocalDateTime dob = LocalDateTime.parse(dateOfBirth, formatter);

                Patient patient = new Patient(fullName, dob, injury);

                out.println(patient.getFullName() + " , " + patient.getDateOfBirth() + " , " + patient.getInjury());
            }
            out.close();
            socket.close();
        }
        catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }
}