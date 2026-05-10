import java.net.*;
import java.io.*;
import java.time.LocalTime;

public class ServeurTemps {

    public static void main(String[] args) {

        try {

            ServerSocket serveur = new ServerSocket(1027);

            System.out.println(
                    "Serveur temps lancé");

            while (true) {

                Socket socket = serveur.accept();

                new ClientTemps(socket).start();
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}