
import java.net.*;
import java.io.*;
import java.util.Scanner;

class Go_Receiver {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5001);

        System.out.println("Waiting for sender...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        int expected = 0;

        while (true) {

            String msg = in.readLine();

            if (msg.equals("END"))
                break;

            if (msg.equals("CHECK")) {

                out.println(expected - 1);
                continue;
            }

            int frame = Integer.parseInt(msg);

            System.out.println("Received Frame: " + frame);

            if (frame == expected) {

                System.out.print("Frame lost? (1=Yes, 0=No): ");
                int loss = sc.nextInt();

                if (loss == 1) {
                    System.out.println("Frame lost!");
                } else {
                    System.out.println("Frame received successfully.");
                    expected++;
                }

            } else {
                System.out.println("Frame discarded!");
            }
        }

        s.close();
        ss.close();
    }
}
