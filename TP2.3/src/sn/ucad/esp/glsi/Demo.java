package sn.ucad.esp.glsi;

import java.util.*;
import sn.ucad.esp.glsi.abstraite.*;
import sn.ucad.esp.glsi.interfaces.*;

public class Demo {

    static Forme formePlusGrande(List<Forme> formes){
        if(formes == null || formes.isEmpty())
            return null;
        Forme max = formes.get(0);
        for(Forme f: formes){
            if(f.aire() > max.aire())
                max = f;
        }
        return max;
    }

    public static void main(String[] args) {
        // Partie 1 : classe abstraite
        List<Forme> formes = List.of(
                new Cercle(2),
                new Rectangle(3, 4),
                new Triangle(3, 4, 5)
        );
        for (Forme f : formes)
            System.out.println(f.description());

        // Partie 2 : interface
        List<Payable> dus = List.of(
                new Facture(100000),
                new Loyer(250000),
                new Abonnement(3)
        );
        for (Payable p : dus)
            System.out.println(Payable.formater(p.montantTTC()));

        List<Loyer> loyers = new ArrayList<>(
                List.of(
                        new Loyer(300000),
                        new Loyer(150000)
                )
        );
        Collections.sort(loyers);
        System.out.println(loyers.get(0).montantHT());

        System.out.println("Plus grande forme: " + formePlusGrande(formes).description());

        // Tri des formes par aire croissante
        List<Forme> formesTriees = new ArrayList<>(formes);
        //Collections.sort(formesTriees, new ComparateurAire());
        Collections.sort(formesTriees);

        System.out.println("Formes triées par aire croissante :");
        for (Forme f : formesTriees)
            System.out.println(f.description());
    }
}