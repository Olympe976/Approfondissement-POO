package sn.ucad.esp.glsi.abstraite;

public class Triangle extends Forme{
    private final double a,b,c;

    public Triangle(double a, double b, double c){
        if (a <= 0 || b <= 0 || c <= 0 ||
                a + b <= c || a + c <= b || b + c <= a) // Pour un triangle, la somme des longueurs de deux côtés doit etre supérieure à celle du troisième
            throw new IllegalArgumentException("Longueurs des côtés invalides! La somme de la longueur de deux des côtés doit être plus grande que celle de la troisième");

        super("Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double perimetre(){
        return this.a + this.b + this.c;
    }

    @Override
    public double aire(){
        // Formule du Héron : aire = ✓[s(s-a)(s-b)(s-c)] avec s le demi périmètre
        //double s = (a + b + c) / 2;
        double s = perimetre() / 2;
        return Math.sqrt(s * (s-a) * (s-b) * (s-c));
    }
}
