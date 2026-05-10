import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ServeurThread {

    public static void main(String[] args) {

        try {

            ServerSocket ss = new ServerSocket(1027);

            System.out.println("Serveur lancé");

            Socket socket = ss.accept();

            System.out.println("Client connecté");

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
                                "Client : " + msg);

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