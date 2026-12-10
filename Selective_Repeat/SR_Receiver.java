
import java.net.*;
import java.io.*;
import java.util.Scanner;

class SR_Receiver {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5002);

        System.out.println("Waiting for sender...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        while (true) {

            String msg = in.readLine();

            if (msg.equals("END"))
                break;

            if (msg.equals("CHECK"))
                continue;

            int frame = Integer.parseInt(msg);

            System.out.println("Received Frame: " + frame);

            System.out.print("Frame lost? (1=Yes, 0=No): ");
            int loss = sc.nextInt();

            if (loss == 1) {
                System.out.println("Frame lost! No ACK sent.");
            } else {
                System.out.println("Frame received successfully.");

                out.println(frame);

                System.out.println("ACK sent: " + frame);
            }
        }

        s.close();
        ss.close();
    }
}
