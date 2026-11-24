import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.*;

public class ER {
    private BlockingQueue<Patient> triageQueue;

    private List<Patient> major;
    private List<Patient> minor;

    public ER(){
        triageQueue = new LinkedBlockingQueue<>();
        major = new ArrayList<>();
        minor = new ArrayList<>();
    }

    /*
    This creates 2 triage objects in the same ER instance and same queue
     */
    public void startTriage(){
        for(int i = 0; i < 3; i++){
            Triage nurse = new Triage(triageQueue, this);
            Thread thread = new Thread(nurse);
            thread.start();
        }
    }
    //Adds patient to the queue
    public void addPatient(Patient patient){
        triageQueue.add(patient);
    }
}