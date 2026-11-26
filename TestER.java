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
}