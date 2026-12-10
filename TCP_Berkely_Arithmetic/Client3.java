
import java.net.*;
import java.io.*;
import java.util.*;

public class Client3 {
    public static void main(String args[]) throws Exception {

        Socket s = new Socket("127.0.0.1", 5006);

        System.out.println("Connected to server!");

        Scanner sc = new Scanner(System.in);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        System.out.println("\n1. Arithmetic Calculator");
        System.out.println("2. Trigonometry Calculator");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        double a, b = 0;
        String op;

        if(choice == 1) {

            System.out.print("Enter first number: ");
            a = sc.nextDouble();

            System.out.print("Enter second number: ");
            b = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            op = sc.next();
        }

        else if(choice == 2) {

            System.out.print("Enter angle in degrees: ");
            a = sc.nextDouble();

            System.out.print("Enter operation (sin/cos/tan): ");
            op = sc.next();
        }

        else {
            System.out.println("Invalid choice!");
            s.close();
            return;
        }

        out.writeInt(choice);
        out.writeDouble(a);
        out.writeDouble(b);
        out.writeUTF(op);

        String result = in.readUTF();

        System.out.println("\n" + result);

        s.close();
    }
}
