
import java.net.*;
import java.io.*;
import java.util.*;

public class UDPClient {

    static void sendPacket(DatagramSocket ds, InetAddress ip,
                           int port, byte data[]) throws Exception {

        DatagramPacket dp = new DatagramPacket(data, data.length, ip, port);

        byte ack[] = new byte[100];

        for(int i = 0; i < 10; i++) {

            ds.send(dp);

            try {
                DatagramPacket reply = new DatagramPacket(ack, ack.length);
                ds.receive(reply);

                DataInputStream in = new DataInputStream(
                    new ByteArrayInputStream(reply.getData(), 0, reply.getLength())
                );

                int receivedAck = in.readInt();

                DataInputStream sent = new DataInputStream(
                    new ByteArrayInputStream(data)
                );

                int sentSeq = sent.readInt();

                if(receivedAck == sentSeq) {
                    return;
                }
            }
            catch(SocketTimeoutException e) {
                System.out.println("ACK not received. Sending again...");
            }
        }

        throw new IOException("Transfer failed: ACK not received");
    }

    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(1000);

        Scanner sc = new Scanner(System.in);

        InetAddress ip = InetAddress.getByName("127.0.0.1");

        System.out.println("1. Script File");
        System.out.println("2. Text File");
        System.out.println("3. Audio File");
        System.out.println("4. Video File");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file path: ");
        String path = sc.nextLine();

        File file = new File(path);

        if(!file.exists() || !file.isFile()) {
            System.out.println("File not found!");
            ds.close();
            return;
        }

        // Send file information
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(bout);

        out.writeInt(-1);
        out.writeBoolean(false);
        out.writeUTF(file.getName());
        out.writeInt(0);

        sendPacket(ds, ip, 5008, bout.toByteArray());

        FileInputStream fin = new FileInputStream(file);

        byte buffer[] = new byte[1024];
        int n;
        int seq = 0;

        while((n = fin.read(buffer)) != -1) {

            bout = new ByteArrayOutputStream();
            out = new DataOutputStream(bout);

            out.writeInt(seq);
            out.writeBoolean(false);
            out.writeUTF("");
            out.writeInt(n);
            out.write(buffer, 0, n);

            sendPacket(ds, ip, 5008, bout.toByteArray());

            seq++;
        }

        // Send final packet
        bout = new ByteArrayOutputStream();
        out = new DataOutputStream(bout);

        out.writeInt(seq);
        out.writeBoolean(true);
        out.writeUTF("");
        out.writeInt(0);

        sendPacket(ds, ip, 5008, bout.toByteArray());

        fin.close();

        System.out.println("File sent successfully!");

        ds.close();
    }
}
