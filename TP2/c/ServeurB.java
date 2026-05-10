import java.net.*;
import java.io.*;

public class ServeurB {

    public static void main(String[] args) {

        try {

            ServerSocket ss = new ServerSocket(1027);

            System.out.println("Serveur lancé");

            Socket socket = ss.accept();

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            String msg;

            while ((msg = br.readLine()) != null) {

                System.out.println("Reçu : " + msg);

                if (msg.equals("stop"))
                    break;
            }

            socket.close();
            ss.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}