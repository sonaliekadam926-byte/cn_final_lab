import java.net.*;
import java.io.*;
class stop_sender
{
    public static void main(String args[]) throws Exception
    {
        Socket s=new Socket("127.0.0.1",5000);
        BufferedReader in=new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out=new PrintWriter(s.getOutputStream(),true);
        int seq=0;
        for(int i=1;i<=5;i++)
        {
            System.out.println("Sending frame:"+seq);
            out.println(seq);
            int ack=Integer.parseInt(in.readLine());
            System.out.println("ACK recieved:"+ack);
            seq=1-seq;
        }
    
     out.println("END");
     s.close();
    }
}