
import java.net.*;

public class UDPServer2 {
    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket(5010);

        System.out.println("Server waiting...");

        while(true) {

            byte data[] = new byte[1024];

            DatagramPacket dp =
                new DatagramPacket(data, data.length);

            ds.receive(dp);

            String msg = new String(dp.getData(), 0, dp.getLength());

            System.out.println("Client: " + msg);

            // Send message back to client
            byte send[] = ("Server: " + msg).getBytes();

            DatagramPacket reply = new DatagramPacket(
                send, send.length,
                dp.getAddress(), dp.getPort());

            ds.send(reply);
        }
    }
}
