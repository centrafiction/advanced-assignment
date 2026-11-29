import java.time.LocalDateTime;

public class TestER {
    public static void main(String[] args) throws InterruptedException {
        ER er = new ER();
        er.startTriage();

        for (int i = 1; i <= 8; i++) {
            Patient p = new Patient(
                    "Major Patient " + i,
                    LocalDateTime.now(),
                    "Chest Pain"
            );
            er.addPatient(p);
        }

        for (int i = 1; i <= 12; i++) {
            Patient p = new Patient(
                    "Minor Patient " + i,
                    LocalDateTime.now(),
                    "Fever"
            );
            er.addPatient(p);
        }

        Thread.sleep(180000);

        System.out.println("Major: " + er.getMajorCount());
        System.out.println("Minor: " + er.getMinorCount());
        System.out.println("Limbo: " + er.getLimboCount());

        System.exit(0);
    }

    /*
                while(true){
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected on address " + clientSocket.getInetAddress());
                Thread thread = new Thread(() -> checkClient(clientSocket));
                thread.start();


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

                        String name = messageSplit[0].trim();
                        LocalDateTime dob = LocalDateTime.parse(messageSplit[1].trim());
                        String injury = messageSplit[2].trim();

                        Patient patient = new Patient(name, dob, injury);

                        addPatient(patient);
                    }
                }
                clientSocket.close();
            }
     */
}