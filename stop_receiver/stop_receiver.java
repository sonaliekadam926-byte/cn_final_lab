
import java.net.*;
import java.io.*;

class stop_receiver {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Waiting for sender...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int expected = 0;

        while (true) {

            String msg = in.readLine();

            if (msg.equals("END"))
                break;

            int frame = Integer.parseInt(msg);

            System.out.println("Received Frame: " + frame);

            if (frame == expected) {

                System.out.println("Frame received successfully.");

                expected = 1 - expected;
            }

            out.println(expected);

            System.out.println("ACK sent: " + expected);
        }

        s.close();
        ss.close();
    }
}
