import java.net.*;
import java.io.*;

public class Receiver8 {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Waiting for Sender...");

        Socket s = ss.accept();

        System.out.println("Sender Connected!");

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        int m = in.readInt();
        String code = in.readUTF();

        System.out.println("Received Hamming Code: " + code);

        int n = code.length();
        int h[] = new int[n+1];

        for(int i = 1; i <= n; i++) {
            h[i] = code.charAt(i-1) - '0';
        }

        int error = 0;

        // Check parity bits
        for(int p = 1; p <= n; p = p*2) {

            int parity = 0;

            for(int i = 1; i <= n; i++) {
                if((i & p) != 0) {
                    parity = parity ^ h[i];
                }
            }

            if(parity == 1) {
                error = error + p;
            }
        }

        if(error == 0) {
            System.out.println("No Error Detected!");
        }
        else {
            System.out.println("Error at position: " + error);

            h[error] = 1 - h[error];

            System.out.println("Error Corrected!");
        }

        System.out.print("Corrected Hamming Code: ");

        for(int i = 1; i <= n; i++) {
            System.out.print(h[i]);
        }

        System.out.print("\nCorrected Data Bits: ");

        for(int i = 1; i <= n; i++) {
            if(i != 1 && i != 2 && i != 4 && i != 8) {
                System.out.print(h[i]);
            }
        }

        System.out.println();

        s.close();
        ss.close();
    }
}
