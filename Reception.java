import java.io.*;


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
            }
        }
        catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
            return;
        }

        String s;

        try{
            while(true){
                s = patientFile.readLine();
                if(s==null){ break; }
            }
        }
        catch (IOException e){
            e.printStackTrace();
            System.exit(1);
        }
    }
}