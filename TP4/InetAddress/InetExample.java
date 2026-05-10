import java.net.*;
import java.util.Scanner;

public class InetExample {

    public static void main(String[] args) {

        try {

            // IP locale
            InetAddress local = InetAddress.getLocalHost();

            System.out.println(
                    "Machine locale : "
                            + local);

            Scanner sc = new Scanner(System.in);

            String host;

            while (true) {

                System.out.print(
                        "Nom machine : ");

                host = sc.nextLine();

                if (host.equals("stop"))
                    break;

                InetAddress ip = InetAddress.getByName(host);

                System.out.println(
                        "Adresse IP : "
                                + ip.getHostAddress());
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}