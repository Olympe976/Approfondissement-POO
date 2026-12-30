package sn.ucad.esp.glsi.location;

import java.time.LocalDate;
import sn.ucad.esp.glsi.location.Contrat.Paiement;

public class DemoLocation {
    public static void main(String[] args) {
        Bien appart = new Bien("B001", "Liberté 6, Dakar", 250000);
        Locataire awa = new Locataire("Awa Diop");

        Contrat contrat = new Contrat(LocalDate.of(2026, 1, 1), appart, awa);

        // Composition : les paiements sont créés par le contrat
        contrat.enregistrerPaiement(LocalDate.of(2026, 1, 5), 250000);
        contrat.enregistrerPaiement(LocalDate.of(2026, 2, 5), 250000);

//        System.out.println("Bien : " + contrat.getBien());
//        System.out.println("Locataire : " + contrat.getLocataire());
//        System.out.println("Nombre de paiements : " + contrat.getPaiements().size());
//        System.out.println("Total payé : " + contrat.totalPaye());
//        System.out.println();

        System.out.println(contrat);

        // Dépendance : génération d'une quittance pour le 2e paiement
        Paiement p = contrat.getPaiements().get(1);
        System.out.println(Quittance.generer(contrat, p));
        System.out.println();

        // Test : la liste des paiements ne peut pas être vidée depuis l'extérieur
        try {
            contrat.getPaiements().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("getPaiements().clear() refusé : liste protégée");
        }
    }
}