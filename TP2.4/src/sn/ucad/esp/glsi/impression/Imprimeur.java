package sn.ucad.esp.glsi.impression;

import sn.ucad.esp.glsi.facturation.*;

public class Imprimeur {
    public void imprimer(Facture f) {
        System.out.println("Facture " + f.getNumero());
        for (String d : f.descriptions())
            System.out.println(" " + d);
        System.out.println(" Total : " + f.total());
    }
}