import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientChat {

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

            Scanner sc = new Scanner(System.in);

            // THREAD réception
            Thread reception = new Thread(() -> {

                try {

                    String msg;

                    while ((msg = br.readLine()) != null) {

                        System.out.println(msg);
                    }

                } catch (Exception e) {

                    System.out.println(e);
                }
            });

            // THREAD envoi
            Thread envoi = new Thread(() -> {

                try {

                    while (true) {

                        String msg = sc.nextLine();

                        pw.println(msg);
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