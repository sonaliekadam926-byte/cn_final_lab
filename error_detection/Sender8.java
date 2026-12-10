import java.net.*;
import java.io.*;
import java.util.*;

public class Sender8 {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        Socket s = new Socket("localhost", 5000);

        System.out.println("Connected to Receiver!");

        System.out.print("Enter number of data bits (7 or 8): ");
        int m = sc.nextInt();

        if(m != 7 && m != 8) {
            System.out.println("Invalid input");
            s.close();
            return;
        }

        int n = (m == 7) ? 11 : 12;
        int h[] = new int[n+1];

        System.out.println("Enter data bits:");

        for(int i = 1; i <= n; i++) {
            if(i != 1 && i != 2 && i != 4 && i != 8) {
                h[i] = sc.nextInt();
            }
        }

        // Calculate parity bits
        for(int p = 1; p <= n; p = p*2) {

            int parity = 0;

            for(int i = 1; i <= n; i++) {
                if((i & p) != 0 && i != p) {
                    parity = parity ^ h[i];
                }
            }

            h[p] = parity;
        }

        String code = "";

        for(int i = 1; i <= n; i++) {
            code = code + h[i];
        }

        System.out.println("Generated Hamming Code: " + code);

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        out.writeInt(m);
        out.writeUTF(code);

        System.out.println("Hamming Code Sent Successfully!");

        s.close();
    }
}
