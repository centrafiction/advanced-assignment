import java.io.IOException;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.*;

/**
 * Represents
 */
public class Triage implements Runnable
{
    private BlockingQueue<Patient> queue;
    private ER er;

    public Triage(BlockingQueue<Patient> queue, ER er){
        this.queue = queue;
        this.er = er;
    }

    @Override
    public void run(){
        Random rand = new Random();
        try {
            while (true) {

                Patient patient = queue.poll(1,  TimeUnit.SECONDS);
                if(patient == null){
                    if(er.isRunning()){
                        break;
                    }
                    continue;
                }
                patient.setStatus("Being Triaged");
                int time = rand.nextInt(5,16);
                Thread.sleep(time * 1000); //sleep is in milliseconds so make is seconds but also minutes in the demo
                //Thread.sleep(time);
                String wing = "";

                switch(patient.getInjury()){
                    case "Chest Pain": // Major
                        wing = "Major";
                        break;
                    case "Head Injury": // Major
                        wing = "Major";
                        break;
                    case "Ankle Sprain": // Minor
                        wing = "Minor";
                        break;
                    case "Fever": // Minor
                        wing = "Minor";
                        break;
                    default:
                        System.out.println("Unknown Injury: "+ patient.getInjury());
                        break;
                }
                if(!wing.isEmpty()){
                    //System.out.println(patient.getFullName() + " -> " + wing);
                    er.sendWing(patient, wing);
                }
            }

        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
    }
}