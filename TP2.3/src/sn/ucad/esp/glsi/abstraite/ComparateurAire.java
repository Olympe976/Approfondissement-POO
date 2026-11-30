package sn.ucad.esp.glsi.abstraite;

import java.util.Comparator;

public class ComparateurAire implements Comparator<Forme> {

    @Override
    public int compare(Forme f1, Forme f2) {
        return Double.compare(f1.aire(), f2.aire());
    }
}