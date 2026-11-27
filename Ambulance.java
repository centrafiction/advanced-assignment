import java.net.Socket;
import java.util.Scanner;
import java.io.IOException;
import java.io.PrintWriter;

public class Ambulance {
    private static final int port = 8888;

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