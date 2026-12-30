package sn.ucad.esp.glsi.reservation;

import java.time.LocalDateTime;

public class Periode {
    private final LocalDateTime debut;
    private final LocalDateTime fin;

    public Periode(LocalDateTime debut, LocalDateTime fin) {
        if (debut == null || fin == null || !debut.isBefore(fin))
            throw new IllegalArgumentException("Période invalide! La date de début doit venir avant celle de fin");
        this.debut = debut;
        this.fin = fin;
    }

    public LocalDateTime getDebut() {
        return debut;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    @Override
    public String toString() {
        return "du " + debut + " au " + fin;
    }
}