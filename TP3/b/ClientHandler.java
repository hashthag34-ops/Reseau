import java.net.*;
import java.io.*;

public class ClientHandler extends Thread {

    private Socket socket;

    private BufferedReader br;

    private PrintWriter pw;

    public ClientHandler(Socket socket) {

        this.socket = socket;

        try {

            br = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            pw = new PrintWriter(
                    socket.getOutputStream(),
                    true);

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    public void sendMessage(String msg) {

        pw.println(msg);
    }

    @Override
    public void run() {

        try {

            String msg;

            while ((msg = br.readLine()) != null) {

                System.out.println(
                        "Message reçu : " + msg);

                // diffuser à tous
                ServeurChat.broadcast(msg);
            }

        } catch (Exception e) {

            System.out.println(
                    "Client déconnecté.");
        }

        // retirer client
        ServeurChat.removeClient(this);

        try {

            socket.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}