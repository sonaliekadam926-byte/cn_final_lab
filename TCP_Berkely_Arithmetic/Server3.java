
import java.net.*;
import java.io.*;

public class Server3 {
    public static void main(String args[]) throws Exception {

        ServerSocket ss = new ServerSocket(5006);
        System.out.println("Server waiting...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int choice = in.readInt();
        double a = in.readDouble();
        double b = in.readDouble();
        String op = in.readUTF();

        double result = 0;
        String answer = "";

        if(choice == 1) {

            switch(op) {
                case "+":
                    result = a + b;
                    break;

                case "-":
                    result = a - b;
                    break;

                case "*":
                    result = a * b;
                    break;

                case "/":
                    if(b == 0) {
                        answer = "Cannot divide by zero";
                    } else {
                        result = a / b;
                    }
                    break;

                default:
                    answer = "Invalid operator";
            }
        }

        else if(choice == 2) {

            double radian = Math.toRadians(a);

            switch(op) {
                case "sin":
                    result = Math.sin(radian);
                    break;

                case "cos":
                    result = Math.cos(radian);
                    break;

                case "tan":
                    result = Math.tan(radian);
                    break;

                default:
                    answer = "Invalid operation";
            }
        }

        else {
            answer = "Invalid choice";
        }

        if(answer.equals("")) {
            answer = "Result = " + result;
        }

        out.writeUTF(answer);

        System.out.println("Calculation completed.");

        s.close();
        ss.close();
    }
}
