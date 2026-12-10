
import java.net.*;
import java.io.*;

class Server1 {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5003);

        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        String msg = in.readLine();

        System.out.println("Client says: " + msg);

        out.println("Hello Client!");

        s.close();
        ss.close();
    }
}
