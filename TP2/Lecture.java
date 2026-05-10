import java.util.Scanner;

public class Lecture {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String msg;

        do {

            System.out.print("Entrer texte : ");
            msg = sc.nextLine();

            System.out.println("Vous avez écrit : " + msg);

        } while (!msg.equals("stop"));

        sc.close();
    }
}