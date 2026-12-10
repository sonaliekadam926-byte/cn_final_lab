
import java.net.*;
import java.io.*;

public class ServerAV {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5007);
        System.out.println("Server waiting...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        String fileName = in.readUTF();
        long size = in.readLong();

        FileOutputStream fout =
            new FileOutputStream("received_" + new File(fileName).getName());

        byte buffer[] = new byte[4096];

        while(size > 0) {
            int n = in.read(buffer, 0,
                (int)Math.min(buffer.length, size));

            if(n == -1) {
                throw new EOFException("File transfer incomplete");
            }

            fout.write(buffer, 0, n);
            size = size - n;
        }

        fout.close();

        System.out.println("File received successfully!");
        System.out.println("Saved as: received_" + new File(fileName).getName());

        s.close();
        ss.close();
    }
}
