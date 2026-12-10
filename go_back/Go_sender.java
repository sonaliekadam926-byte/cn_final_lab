
import java.net.*;
import java.io.*;

class Go_sender {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5001);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int window = 3;
        int total = 6;
        int base = 0;

        while (base < total) {

            System.out.println("\nSending window:");

            int end = Math.min(base + window - 1, total - 1);

            for (int i = base; i <= end; i++) {

                System.out.println("Sending Frame: " + i);
                out.println(i);
            }

            out.println("CHECK");

            int ack = Integer.parseInt(in.readLine());

            System.out.println("ACK received: " + ack);

            if (ack >= base) {
                base = ack + 1;
            } else {
                System.out.println("Retransmitting from Frame: " + base);
            }
        }

        out.println("END");

        System.out.println("\nAll frames transmitted successfully.");

        s.close();
    }
}
