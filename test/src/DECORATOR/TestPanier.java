package test.DECORATOR;

import DECORATOR.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
 * Tests pour panier.
 * On verifie surtout le prix et le string, le reste c'est du detail.
 */
public class TestPanier {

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
    public void testPrixPanier() {
        element base = new FakeElement("velo", 100.0);
        panier p = new panier(base, 0.0);
        assertEquals(110.0, p.getPrix(), 0.000001);
    }

    @Test
    public void testToStringPanierContientAccessoire() {
        element base = new FakeElement("velo", 10.0);
        panier p = new panier(base, 0.0);
        String s = p.toString();
        assertTrue(s.contains("velo"));
        assertTrue(s.contains("accesoire")); // oui ya une faute dans le code aussi
        assertTrue(s.toLowerCase().contains("panier"));
    }

    @Test
    public void testPanierSansElementPlante() {
        // ici on simule un dev qui passe null (pas ouf mais faut voir ce que ca fait)
        panier p = new panier(null, 0.0);
        assertThrows(NullPointerException.class, p::getPrix);
        assertThrows(NullPointerException.class, p::toString);
    }
}
