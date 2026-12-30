package sn.ucad.esp.glsi.location;

import sn.ucad.esp.glsi.location.Contrat.Paiement;

public class Quittance {

    public static String generer(Contrat c, Paiement p) {
        if (c == null || p == null)
            throw new IllegalArgumentException("Contrat ou paiement manquant ou nul");
        if (!c.getPaiements().contains(p))
            throw new IllegalArgumentException("Ce paiement n'appartient pas à ce contrat");

        return String.format(
                "QUITTANCE DE LOYER\n" +
                        "Locataire : %s\n" +
                        "Bien : %s\n" +
                        "Loyer : %.0f FCFA\n" +
                        "Date du paiement : %s",
                c.getLocataire().getNom(),
                c.getBien().getAdresse(),
                p.getMontant(),
                p.getDate()
        );
    }
}