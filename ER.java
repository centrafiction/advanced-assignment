import java.io.*;
import java.net.*;
import java.util.concurrent.*;
import java.util.*;
import java.time.LocalDateTime;

public class ER {
    private BlockingQueue<Patient> triageQueue;

    private final int port = 8888;

    private List<Patient> patientList = new ArrayList<>();
    private List<Patient> major;
    private List<Patient> minor;
    private Queue<LimboPatient> limbo;
    private List<Thread> triageThreads = new ArrayList<>();

    private volatile boolean running = false;

    private final int MAJOR_CAPACITY = 5;
    private final int MINOR_CAPACITY = 10;

    public synchronized int getMajorCount(){
        return major.size();
    }
    public synchronized int getMinorCount(){
        return minor.size();
    }
    public synchronized int getLimboCount(){
        return limbo.size();
    }

    public ER(){
        triageQueue = new LinkedBlockingQueue<>();
        major = new ArrayList<>();
        minor = new ArrayList<>();
        limbo = new LinkedList<>();
    }


    /*
    This creates 2 triage objects in the same ER instance and same queue
     */
    public void startTriage(){
        for(int i = 0; i < 3; i++){
            Thread thread = new Thread(new Triage(triageQueue,this));
            triageThreads.add(thread);
            thread.start();
        }
    }
    //Adds patient to the queue
    public void addPatient(Patient patient){
        patientList.add(patient);
        displayPatient();
        triageQueue.add(patient);
    }
    public void triageWait(){
        for(Thread thread : triageThreads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("All nurses are occupied");
    }

    public synchronized void sendWing(Patient patient, String wing){
        patient.setWing(wing);
        if(!patientList.contains(patient)){
            patientList.add(patient);
        }

        //System.out.println(patient.getFullName() + " assigned to " + wing);
        if(wing.equals("Major")){
            if(major.size() < MAJOR_CAPACITY) {
                major.add(patient);
                System.out.println(patient.getFullName() + " Sent to Major Incidents");

                patient.setStatus("Being Investigated");

                Thread thread = new Thread(new Investigation(patient, this, "Major"));
                thread.start();
            } else{
                limbo.add(new LimboPatient(patient, wing));
                patient.setStatus("In Limbo");
            }
        } else if(wing.equals("Minor")){
            if(minor.size() < MINOR_CAPACITY) {
                minor.add(patient);
                System.out.println(patient.getFullName() + " Sent to Minor Incidents");

                patient.setStatus("Being Investigated");

                Thread thread = new Thread(new Investigation(patient, this, "Minor"));
                thread.start();
            }else {
                limbo.add(new LimboPatient(patient, wing));
                patient.setStatus("In Limbo");
            }
            displayPatient();
        }
    }
    /*
    finishInvetsigation METHOD checks to see if the investigation is finished
    then it removes the patient from the wing and moves a pateint from limbo to
    the wing the need to go to
    */
    public synchronized void finishInvestigation(Patient patient, String wing, String outcome){
        patient.setStatus(outcome);
        if (wing.equals("Major")) {
            major.remove(patient);
        } else if (wing.equals("Minor")) {
            minor.remove(patient);
        }
        System.out.println("Investigation finished for: " + patient.getFullName());
        moveOutLimbo(wing);
    }

    /*
    moveOutLimbo METHOD
    */
    public synchronized void moveOutLimbo(String wing){
        Iterator<LimboPatient> it = limbo.iterator();
        while(it.hasNext()){
            LimboPatient waiting = it.next();

            if(waiting.getWing().equals(wing)){
                if(wing.equals("Major") && major.size() < MAJOR_CAPACITY){
                    major.add(waiting.getPatient());
                    waiting.getPatient().setStatus("Being Investigated");
                    Thread thread = new Thread(new Investigation(waiting.getPatient(),this,"Major"));
                    thread.start();
                } else if(wing.equals("Minor") && minor.size() < MINOR_CAPACITY){
                    minor.add(waiting.getPatient());
                    waiting.getPatient().setStatus("Being Investigated");
                    Thread thread = new Thread(new Investigation(waiting.getPatient(),this,"Minor"));
                    thread.start();
                } else {
                    continue;
                }
                it.remove();
                break;
            }
        }
    }

    public void investigationWaiting(){
        while(true){
            synchronized (this){
                if(major.isEmpty() && minor.isEmpty() && limbo.isEmpty()){
                    break;
                }
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("All Investigations Completed.");
    }


    public void RunServer(){
        ServerSocket serverSocket = null;
        try {
            serverSocket = new ServerSocket(port);
            ServerSocket serverSocket2 = serverSocket;
            System.out.println("Waiting for Incoming connections on port " + port);

            Thread shutdownThread = new Thread(() -> {
                while(!running){
                    try{
                        Thread.sleep(100);
                    }  catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                triageWait();

                try{
                    serverSocket2.close();
                } catch (IOException e){
                    e.printStackTrace();
                }
                investigationWaiting();
            });
            shutdownThread.start();

            while(true){
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected on address " + clientSocket.getInetAddress());
                Thread thread = new Thread(() -> checkClient(clientSocket));
                thread.start();

            }
        } catch (SocketException e) {
            System.out.println("Client disconnected on port " + port);
        }
        catch(IOException e){e.printStackTrace();}
    }
        public void checkClient(Socket clientSocket){
        boolean isReception = false;
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String message;

            while((message = in.readLine()) != null){
                System.out.println("Received " + message);

                String[] messageSplit = message.split(",");
                if(messageSplit[0].equals("AMBULANCE")){
                    String name = messageSplit[1].trim();
                    LocalDateTime dob = LocalDateTime.parse(messageSplit[2].trim());
                    String injury = messageSplit[3].trim();

                    Patient patient = new Patient(name, dob, injury);

                    if(injury.equals("Chest Pain") || injury.equals("Head Injury")){
                        sendWing(patient, "Major");
                    } else if(injury.equals("Ankle Sprain") || injury.equals("Fever")){
                        sendWing(patient, "Minor");
                    }
                }
                else {
                    isReception = true;
                    String name = messageSplit[0].trim();
                    LocalDateTime dob = LocalDateTime.parse(messageSplit[1].trim());
                    String injury = messageSplit[2].trim();

                    Patient patient = new Patient(name, dob, injury);

                    addPatient(patient);
                }
            }
            clientSocket.close();
            if(isReception){
                running = true;
                System.out.println("Reception is finished sending patients over.");
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    public boolean isRunning(){
        return running;
    }
    public synchronized void displayPatient(){
        /*
        System.out.println("ID: " + " Patient Name: " + " Status:  " + "     HOSPITAL DASHBOARD");
        for(Patient patient : patientList){
            System.out.println(patient.getDisplayID() + "   | "
                    + patient.getFullName() + "  | "
                    + patient.getStatus() + "  | ["
                    + patient.getStatusTiming() + "/"
                    + patient.getTotalTiming() + "]"
            );
        }
         */
        System.out.println("======================= ER DASHBOARD ==============================");

        for (Patient patient : patientList){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + "  | "
                        + patient.getStatus() + "  | ["
                        + patient.getStatusTiming() + "/"
                        + patient.getTotalTiming() + "]"
                );
        }
        System.out.println("\n=================== AWAITING TRIAGE ============================");

        for (Patient patient : patientList){
            if(patient.getStatus().equals("Awaiting Triage")){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + "  | "
                        + patient.getStatus() + "  |"
                );
            }
        }

        System.out.println("\n=================== BEING TRIAGED =============================");

        for (Patient patient : patientList){
            if(patient.getStatus().equals("Being Triaged")){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + "  | "
                        + patient.getStatus() + "  |"
                );
            }
        }
        System.out.println("\n=================== BEING INVESTIGATED ============================");

        for (Patient patient : patientList){
            if(patient.getStatus().equals("Being Investigated")){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + " |"
                        + patient.getStatus() + "| "
                        + patient.getWing() + " Incidents|"
                );
            }
        }

        System.out.println("\n=================== IN LIMBO ====================================");

        for (Patient patient : patientList){
            if(patient.getStatus().equals("In Limbo")){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + "  | "
                        + patient.getStatus() + " |"
                );
            }
        }
        System.out.println("\n =================== FINAL OUTCOME ===============================");

        for (Patient patient : patientList){
            if(patient.getStatus().equals("Discharged")||patient.getStatus().equals("24-Hour Observation")||patient.getStatus().equals("Moved Wings")){
                System.out.println(patient.getDisplayID() + "   | "
                        + patient.getFullName() + "  | "
                        + patient.getStatus() + "  | ["
                        + patient.getStatusTiming() + "/"
                        + patient.getTotalTiming() + "]"
                );
            }
        }
        System.out.println("===================================================================");
    }

    public void startDashBoard(){
        Thread dashboardthread = new Thread(() -> {
            while(true){
                try{
                    Thread.sleep(1000);
                    displayPatient();
                } catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        dashboardthread.start();
    }

    public static void main(String[] args) {

        ER er = new ER();
        er.startTriage();
        er.startDashBoard();
        er.RunServer();


    }
}