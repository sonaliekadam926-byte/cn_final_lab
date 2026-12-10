import java.net.*;
import java.io.*;

public class Receiver9 {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Waiting for Sender...");

        Socket s = ss.accept();

        System.out.println("Sender Connected!");

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        String data = in.readUTF();
        String divisor = in.readUTF();

        System.out.println("Received Data: " + data);

        int n = data.length();
        int m = divisor.length();

        int temp[] = new int[n];
        int div[] = new int[m];

        for(int i = 0; i < n; i++) {
            temp[i] = data.charAt(i) - '0';
        }

        for(int i = 0; i < m; i++) {
            div[i] = divisor.charAt(i) - '0';
        }

        // XOR division
        for(int i = 0; i <= n-m; i++) {

            if(temp[i] == 1) {

                for(int j = 0; j < m; j++) {
                    temp[i+j] = temp[i+j] ^ div[j];
                }
            }
        }

        int error = 0;

        System.out.print("CRC Remainder: ");

        for(int i = n-m+1; i < n; i++) {

            System.out.print(temp[i]);

            if(temp[i] != 0) {
                error = 1;
            }
        }

        if(error == 0) {
            System.out.println("\nNo Error Detected!");
        }
        else {
            System.out.println("\nError Detected!");
        }

        s.close();
        ss.close();
    }
}
