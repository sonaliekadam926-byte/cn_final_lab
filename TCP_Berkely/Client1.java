
import java.net.*;
import java.io.*;

class Client1 {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5003);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        out.println("Hello Server!");

        String msg = in.readLine();

        System.out.println("Server says: " + msg);

        s.close();
    }
}
