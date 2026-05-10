import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientScan {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            try {

                System.out.print(
                        "Adresse IP : ");

                String ip = sc.nextLine();

                if (ip.equals("stop"))
                    break;

                Socket socket = new Socket();

                // timeout 2 sec
                socket.connect(
                        new InetSocketAddress(
                                ip,
                                1027),
                        2000);

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()));

                String msg = br.readLine();

                System.out.println(msg);

                socket.close();

            } catch (Exception e) {

                System.out.println(
                        "Machine inactive.");
            }
        }
    }
}