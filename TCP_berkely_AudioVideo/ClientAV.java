
import java.net.*;
import java.io.*;
import java.util.*;

public class ClientAV {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5007);

        Scanner sc = new Scanner(System.in);

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        System.out.println("1. Audio File Transfer");
        System.out.println("2. Video File Transfer");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String fileName;

        if(choice == 1) {
            System.out.print("Enter audio file path: ");
            fileName = sc.nextLine();
        }
        else if(choice == 2) {
            System.out.print("Enter video file path: ");
            fileName = sc.nextLine();
        }
        else {
            System.out.println("Invalid choice!");
            s.close();
            return;
        }

        File file = new File(fileName);

        if(!file.exists() || !file.isFile()) {
            System.out.println("File not found!");
            s.close();
            return;
        }

        FileInputStream fin = new FileInputStream(file);

        out.writeUTF(file.getName());
        out.writeLong(file.length());

        byte buffer[] = new byte[4096];
        int n;

        while((n = fin.read(buffer)) != -1) {
            out.write(buffer, 0, n);
        }

        out.flush();

        System.out.println("File sent successfully!");

        fin.close();
        s.close();
    }
}
