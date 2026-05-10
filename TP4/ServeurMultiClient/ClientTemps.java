import java.net.*;
import java.io.*;
import java.time.LocalTime;

public class ClientTemps extends Thread {

    private Socket socket;

    public ClientTemps(Socket socket) {

        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            PrintWriter pw = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            while (true) {

                pw.println(
                        "Heure serveur : "
                                + LocalTime.now());

                Thread.sleep(2000);
            }

        } catch (Exception e) {

            System.out.println(
                    "Client déconnecté");
        }
    }
}