package sn.ucad.esp.glsi.reservation;

public interface Reservable {
    boolean estLibre(Periode p);
    boolean reserver(Periode p);
}
