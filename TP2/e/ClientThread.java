import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientThread {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket(
                    "localhost",
                    1027);

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            PrintWriter pw = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            // THREAD réception
            Thread reception = new Thread(() -> {

                try {

                    String msg;

                    while ((msg = br.readLine()) != null) {

                        System.out.println(
                                "Serveur : " + msg);

                        if (msg.equals("stop")) {

                            System.exit(0);
                        }
                    }

                } catch (Exception e) {

                    System.out.println(e);
                }
            });

            // THREAD envoi
            Thread envoi = new Thread(() -> {

                try {

                    Scanner sc = new Scanner(System.in);

                    String msg;

                    while (true) {

                        msg = sc.nextLine();

                        pw.println(msg);

                        if (msg.equals("stop")) {

                            System.exit(0);
                        }
                    }

                } catch (Exception e) {

                    System.out.println(e);
                }
            });

            reception.start();
            envoi.start();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}