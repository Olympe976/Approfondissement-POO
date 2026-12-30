package sn.ucad.esp.glsi.notes;

import java.util.Scanner;

public class GestionNotes {

    public static void enregistrerNote(double note) throws NoteInvalideException {
        if(note < 0.0 || note > 20.0){
            throw new NoteInvalideException(note);
        }

        System.out.println("Note enregistrée: " + note + "/20\n");
    }

    private static void verifierNote(double note) throws NoteInvalideException {
        if (note < 0.0 || note > 20.0) {
            throw new NoteInvalideException(note);
        }
    }

    public static double saisirNote(Scanner sc) {
        while (true) {
            System.out.print("Saisir une note : ");
            try {
                double note = Double.parseDouble(sc.nextLine());
                verifierNote(note);
                return note;
            } catch (NumberFormatException e) {
                System.out.println("Entrez un nombre valide !");
            } catch (NoteInvalideException e) {
                System.out.println(e.getMessage());
            }
        }
    }



    public static void main(String args[]){

        System.out.println("Enregistrement de deux notes: 15 et 37");
        try {
            enregistrerNote(15);
        }
        catch(NoteInvalideException e){
            System.out.println("Erreur: " + e.getMessage());
        }

        try {
            enregistrerNote(37);
        }
        catch(NoteInvalideException e){
            System.out.println("Erreur: " + e.getMessage());
        }

        System.out.println("=======Saisie de note=========");
        Scanner sc = new Scanner(System.in);

        double noteSaisie = saisirNote(sc);
        System.out.println("Note saisie : " + noteSaisie + "/20");

        sc.close();
    }

}
