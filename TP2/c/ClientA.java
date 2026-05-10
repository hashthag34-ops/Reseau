import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientA {

    public static void main(String[] args) {

        try {

            String serveurIP = "192.168.1.15";
            Socket socket = new Socket(serveurIP, 1027);

            PrintWriter pw = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            Scanner sc = new Scanner(System.in);

            String msg;

            do {

                System.out.print("Message : ");
                msg = sc.nextLine();

                pw.println(msg);

            } while (!msg.equals("stop"));

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}