import java.net.*;

public class ScanReseau {

    public static void main(String[] args) {

        String base = "192.168.1.";

        for (int i = 1; i <= 25; i++) {

            String ip = base + i;

            try {

                Socket socket = new Socket();

                socket.connect(
                        new InetSocketAddress(
                                ip,
                                1027),
                        500);

                System.out.println(
                        ip + " ACTIVE");

                socket.close();

            } catch (Exception e) {

                System.out.println(
                        ip + " inactive");
            }
        }
    }
}