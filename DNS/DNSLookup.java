import java.net.*;
import java.util.*;
public class DNSLookup
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.URL to ip");
        System.out.println("2.ip to url");
        System.out.println("Enter ur choice:");
        int ch=sc.nextInt();
        if(ch==1)
        {
            System.out.println("enter url:");
            String url=sc.next();
            InetAddress ip=InetAddress.getByName(url);
            System.out.println("ip:"+ip.getHostAddress());
            
        }
        else if(ch==2)
        {
            System.out.println("Enter ip address");
            String add=sc.next();
              InetAddress ip=InetAddress.getByName(add);
               System.out.println("URL: " + ip.getHostName())

       
        }
        else
        {
            System.out.println("Invalid choice");
        }
    }
}