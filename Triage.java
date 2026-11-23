import java.io.IOException;
import java.net.Socket;
import java.util.Random;


public class Triage implements Runnable
{
    private final Socket socket;
    private Patient patient;

    public Triage(Socket socket) throws IOException
    {
        this.socket = socket;

    }

    @Override
    public void run(){
        Random rand = new Random();
        try {
            while (true) {
                Patient patient = queue.take();
                int time = rand.nextInt(5,16);
                Thread.sleep(time * 1000); //sleep is in milliseconds so make is seconds but also minutes in the demo
                switch(patient.getInjury()){
                    case "Chest Pain": // Major
                        break;
                    case "Head Injury": // Major
                        break;
                    case "Ankle Sprain": // Minor
                        break;
                    case "Fever": // Minor
                        break;
                    default:
                        break;
                }
            }

        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
    }
}