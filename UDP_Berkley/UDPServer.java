
import java.net.*;
import java.io.*;

public class UDPServer {
    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket(5008);
        System.out.println("UDP Server waiting...");

        byte buffer[] = new byte[1500];

        // Receive file information
        DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
        ds.receive(dp);

        DataInputStream in = new DataInputStream(
            new ByteArrayInputStream(dp.getData(), 0, dp.getLength())
        );

        int seq = in.readInt();
        boolean last = in.readBoolean();
        String fileName = in.readUTF();
        int length = in.readInt();

        String receivedName = "received_" + new File(fileName).getName();

        FileOutputStream fout = new FileOutputStream(receivedName);

        InetAddress address = dp.getAddress();
        int port = dp.getPort();

        // Send ACK for file information
        ByteArrayOutputStream bout = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(bout);
        out.writeInt(-1);

        byte ackData[] = bout.toByteArray();
        ds.send(new DatagramPacket(ackData, ackData.length, address, port));

        System.out.println("Receiving: " + fileName);

        int expected = 0;
        boolean completed = false;

        while(!completed) {

            dp = new DatagramPacket(buffer, buffer.length);
            ds.receive(dp);

            in = new DataInputStream(
                new ByteArrayInputStream(dp.getData(), 0, dp.getLength())
            );

            seq = in.readInt();
            last = in.readBoolean();
            in.readUTF();
            length = in.readInt();

            byte data[] = new byte[length];
            in.readFully(data);

            if(seq == expected) {
                fout.write(data);
                expected++;

                if(last) {
                    completed = true;
                }
            }

            // Acknowledge received packet
            bout = new ByteArrayOutputStream();
            out = new DataOutputStream(bout);
            out.writeInt(seq);

            ackData = bout.toByteArray();

            ds.send(new DatagramPacket(
                ackData, ackData.length, dp.getAddress(), dp.getPort()
            ));
        }

        fout.close();

        System.out.println("File received successfully!");
        System.out.println("Saved as: " + receivedName);

        ds.close();
    }
}
