import java.net.Socket;
import java.util.Scanner;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *  Represents an Ambulance client that sends patient information
 *  directly to the ER server bypassing Triage
 */
public class Ambulance {
    /**
     * The port used to connect to the server
     */
    private static final int port = 8888;

    /**
     * Client connects to ER server and sends patient information
     * received through command line arguments
     *
     * @param args The patient's Full Name, Date and Time of birth and Injury
     */
    public static void main(String[] args) {
        String fullName = args[0].trim();
        String dob = args[1].trim();
        String injury = args[2].trim();
        Socket socket;
        PrintWriter out;

        try{
            socket = new Socket("localhost", port);
            out = new PrintWriter(socket.getOutputStream(), true);

            out.println("AMBULANCE," + fullName + " , " + dob + " , " + injury);

            out.close();
            socket.close();
        } catch (IOException e){
            e.printStackTrace();
        }

    }
}