import java.net.*;
import java.io.*;
import java.time.LocalTime;

public class ServeurActif {

    public static void main(String[] args) {

        try {

            ServerSocket serveur = new ServerSocket(1027);

            System.out.println(
                    "Serveur actif...");

            while (true) {

                Socket socket = serveur.accept();

                PrintWriter pw = new PrintWriter(
                        socket.getOutputStream(),
                        true);

                pw.println(
                        "Machine active - Heure : "
                                + LocalTime.now());

                socket.close();
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}