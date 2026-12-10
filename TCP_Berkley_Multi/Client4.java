
import java.net.*;
import java.io.*;
import java.util.*;

public class Client4{
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5009);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Receiving messages
        Thread t = new Thread(() -> {
            try {
                String msg;
                while((msg = in.readLine()) != null) {
                    System.out.println("Received: " + msg);
                }
            } catch(Exception e) {
                System.out.println("Disconnected");
            }
        });

        t.start();

        // Sending messages
        Scanner sc = new Scanner(System.in);

        while(true) {
            String msg = sc.nextLine();

            if(msg.equalsIgnoreCase("exit"))
                break;

            out.println(msg);
        }

        s.close();
    }
}
