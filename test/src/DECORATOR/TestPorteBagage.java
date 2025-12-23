package test.DECORATOR;

import DECORATOR.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Tests pour porteBagage.
 * On test le multiplicateur 1.15 et la chaine de toString.
 */
public class TestPorteBagage {

    private static class FakeElement implements element {
        private final double prix;
        private final String nom;

        FakeElement(String nom, double prix) {
            this.nom = nom;
            this.prix = prix;
        }

        @Override
        public double getPrix() {
            return prix;
        }

        @Override
        public String toString() {
            return nom;
        }
    }

    @Test
    public void testPrixPorteBagage() {
        element base = new FakeElement("velo", 200.0);
        porteBagage pb = new porteBagage(base, 0.0);
        assertEquals(230.0, pb.getPrix(), 0.000001);
    }

    @Test
    public void testToStringPorteBagageContientAccessoire() {
        element base = new FakeElement("velo", 10.0);
        porteBagage pb = new porteBagage(base, 0.0);
        String s = pb.toString();
        assertTrue(s.contains("velo"));
        assertTrue(s.contains("accesoire"));
        assertTrue(s.toLowerCase().contains("porte"));
    }

    @Test
    public void testConstructeurVideFaitNpeSiOnUtilise() {
        // le c   onstructeur vide set juste le str, mais element reste null
        // donc logique qu   e ca plante si on appelle getPrix/toString
        porteBagage pb = new porteBagage();
        assertThrows(NullPointerException.class, pb::getPrix);
        assertThrows(NullPointerException.class, pb::toString);
    }
}
