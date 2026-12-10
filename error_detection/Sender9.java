import java.net.*;
import java.io.*;
import java.util.*;

public class Sender9 {
    public static void main(String args[]) throws Exception {

        Scanner sc = new Scanner(System.in);

        Socket s = new Socket("localhost", 5000);

        System.out.println("Connected to Receiver!");

        System.out.print("Enter number of data bits: ");
        int n = sc.nextInt();

        int data[] = new int[n];

        System.out.println("Enter data bits:");

        for(int i = 0; i < n; i++) {
            data[i] = sc.nextInt();
        }

        System.out.print("Enter number of divisor bits: ");
        int m = sc.nextInt();

        int div[] = new int[m];

        System.out.println("Enter divisor bits:");

        for(int i = 0; i < m; i++) {
            div[i] = sc.nextInt();
        }

        int temp[] = new int[n+m-1];

        // Append m-1 zeros
        for(int i = 0; i < n; i++) {
            temp[i] = data[i];
        }

        // XOR division
        for(int i = 0; i < n; i++) {

            if(temp[i] == 1) {

                for(int j = 0; j < m; j++) {
                    temp[i+j] = temp[i+j] ^ div[j];
                }
            }
        }

        System.out.print("CRC Remainder: ");

        String remainder = "";

        for(int i = n; i < n+m-1; i++) {
            System.out.print(temp[i]);
            remainder = remainder + temp[i];
        }

        // Generate transmitted data
        String sent = "";

        for(int i = 0; i < n; i++) {
            sent = sent + data[i];
        }

        sent = sent + remainder;

        System.out.println("\nTransmitted Data: " + sent);

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        out.writeUTF(sent);
        out.writeUTF(convertToString(div));

        System.out.println("Data Sent Successfully!");

        s.close();
    }

    static String convertToString(int div[]) {

        String str = "";

        for(int i = 0; i < div.length; i++) {
            str = str + div[i];
        }

        return str;
    }
}
