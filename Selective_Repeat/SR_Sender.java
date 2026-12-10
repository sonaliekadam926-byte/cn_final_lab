
import java.net.*;
import java.io.*;

class SR_Sender {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5002);

        s.setSoTimeout(3000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int total = 6;
        int window = 3;

        boolean acked[] = new boolean[total];

        for (int base = 0; base < total; base += window) {

            int end = Math.min(base + window, total);

            while (true) {

                int pending = 0;

                for (int i = base; i < end; i++) {

                    if (!acked[i]) {
                        System.out.println("Sending Frame: " + i);
                        out.println(i);
                        pending++;
                    }
                }

                out.println("CHECK");

                if (pending == 0)
                    break;

                for (int i = 0; i < pending; i++) {

                    try {
                        int ack = Integer.parseInt(in.readLine());

                        System.out.println("ACK received: " + ack);

                        acked[ack] = true;

                    } catch (SocketTimeoutException e) {
                        System.out.println("Timeout! Resending missing frames.");
                        break;
                    }
                }

                boolean done = true;

                for (int i = base; i < end; i++) {
                    if (!acked[i])
                        done = false;
                }

                if (done)
                    break;
            }
        }

        out.println("END");

        System.out.println("All frames transmitted successfully.");

        s.close();
    }
}
