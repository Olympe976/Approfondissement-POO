package sn.ucad.esp.glsi.lecture;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestCatch {

    public static void lireFichier(String chemin) throws IOException {
        try (BufferedReader lecteur = new BufferedReader(new FileReader(chemin))) {
            System.out.println(lecteur.readLine());
        }
    }

    public static void main(String[] args) {
        try {
            lireFichier("notes.txt");
        } catch (IOException e) {
            System.out.println("erreur de lecture");
        } catch (Exception e) {
            System.out.println("erreur");
        }
    }
}

