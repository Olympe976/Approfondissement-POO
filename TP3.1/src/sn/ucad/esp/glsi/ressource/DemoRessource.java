package sn.ucad.esp.glsi.ressource;

public class DemoRessource {
    public static void main(String[] args) {
        try (
                Ressource r1 = new Ressource("A");
                Ressource r2 = new Ressource("B")
        ) {
            r1.utiliser();
            r2.utiliser();
            throw new IllegalStateException("panne"); // test d'exception
        } catch (IllegalStateException e) {
            System.out.println("capture : " + e.getMessage());
        }
    }
}