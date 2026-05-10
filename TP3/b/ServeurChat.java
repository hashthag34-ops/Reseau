import java.net.*;
import java.io.*;
import java.util.*;

public class ServeurChat {

    // liste des clients
    static ArrayList<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {

        try {

            ServerSocket serveur = new ServerSocket(1027);

            System.out.println(
                    "Serveur chat lancé...");

            while (true) {

                Socket socket = serveur.accept();

                System.out.println(
                        "Nouveau client connecté.");

                ClientHandler client = new ClientHandler(socket);

                synchronized (clients) {

                    clients.add(client);
                }

                client.start();
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // diffusion message
    public static void broadcast(String message) {

        synchronized (clients) {

            for (ClientHandler c : clients) {

                c.sendMessage(message);
            }
        }
    }

    // supprimer client
    public static void removeClient(
            ClientHandler client) {

        synchronized (clients) {

            clients.remove(client);
        }
    }
}