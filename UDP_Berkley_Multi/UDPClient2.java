
import java.net.*;
import java.util.*;

public class UDPClient2 {
    public static void main(String args[]) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("127.0.0.1");

        Scanner sc = new Scanner(System.in);

        // Receiving thread
        Thread t = new Thread(() -> {
            try {
                while(true) {
                    byte data[] = new byte[1024];

                    DatagramPacket dp =
                        new DatagramPacket(data, data.length);

                    ds.receive(dp);

                    String msg = new String(
                        dp.getData(), 0, dp.getLength());

                    System.out.println(msg);
                }
            } catch(Exception e) {
                // Socket closed
            }
        });

        t.start();

        // Sending messages
        while(true) {

            String msg = sc.nextLine();

            byte data[] = msg.getBytes();

            DatagramPacket dp = new DatagramPacket(
                data, data.length, ip, 5010);

            ds.send(dp);

            if(msg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        ds.close();
    }
}
