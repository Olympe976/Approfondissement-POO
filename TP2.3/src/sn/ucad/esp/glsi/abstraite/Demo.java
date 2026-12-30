package sn.ucad.esp.glsi.abstraite;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        List<Forme> formes = List.of(
                new Cercle(2),
                new Rectangle(3, 4),
                new Triangle(5,2,5)
        );
        for (Forme f : formes)
            System.out.println(f.description());
    }
}
