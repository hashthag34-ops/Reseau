import java.io.*;
import java.util.Scanner;

public class CopieFichier {

    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);

        System.out.print("Fichier source : ");

        String in = clavier.nextLine();

        System.out.print("Fichier destination : ");

        String out = clavier.nextLine();

        try {

            Scanner fichier = new Scanner(new File(in));

            PrintStream ps = new PrintStream(out);

            while (fichier.hasNextLine()) {

                String ligne = fichier.nextLine();

                ps.println(ligne);
            }

            fichier.close();
            ps.close();

            System.out.println(
                    "Copie terminée.");

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}