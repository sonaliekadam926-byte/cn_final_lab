
import java.net.*;
import java.io.*;

public class Server4 {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5009);
        System.out.println("Server waiting...");

        while(true) {
            Socket s = ss.accept();
            System.out.println("Client connected!");

            Thread t = new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    String msg;

                    while((msg = in.readLine()) != null) {
                        System.out.println("Client: " + msg);
                    }

                } catch(Exception e) {
                    System.out.println("Client disconnected");
                }
            });

            t.start();
        }
    }
}
