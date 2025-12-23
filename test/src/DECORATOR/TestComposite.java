package test.DECORATOR;

import DECORATOR.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

/*
 * Tests vite fais pour le package DECORATOR.
 * C'est pas parfait mais ca verifie les trucs important.
 */
public class TestComposite {

    // petit element bidon pour tester (mock maison)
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
    public void testCompositeVidePrixEtString() {
        composite c = new composite();
        assertEquals(0.0, c.getPrix(), 0.000001);
        String s = c.toString();
        assertTrue(s.contains("Composite"));
        assertTrue(s.contains("aucun"));
        assertTrue(s.contains("0.0€"));
    }

    @Test
    public void testAddNullDeclencheErreur() {
        composite c = new composite();
        assertThrows(NullPointerException.class, () -> c.add(null));
    }

    @Test
    public void testAddEtRetrieve() {
        composite c = new composite();
        element base = new FakeElement("velo", 10.0);

        Decorator pb = new porteBagage(base, 0.0);
        Decorator pa = new panier(base, 0.0);

        c.add(pb);
        c.add(pa);

        assertEquals(pb, c.retrieve(0));
        assertEquals(pa, c.retrieve(1));
        assertEquals(2, c.getDecorators().size());
    }

    @Test
    public void testApplatissementSiOnAjouteUnComposite() {
        element base = new FakeElement("velo", 10.0);

        composite c1 = new composite();
        composite c2 = new composite();

        c1.add(new panier(base, 0.0));
        c2.add(new porteBagage(base, 0.0));
        c2.add(new panier(base, 0.0));

        // ici on ajoute un composite dans un composite on doit  doit applatir
        c1.add(c2);

        assertEquals(3, c1.getDecorators().size());
        // pas de composite a l'interieur normalement
        assertFalse(c1.getDecorators().get(0) instanceof composite);
        assertFalse(c1.getDecorators().get(1) instanceof composite);
        assertFalse(c1.getDecorators().get(2) instanceof composite);
    }

    @Test
    public void testPrixTotalSommeDesDecorateurs() {
        element base = new FakeElement("velo", 100.0);
        composite c = new composite();

        // panier = base*1.10 = 110
        // porteBagage = base*1.15 = 115
        c.add(new panier(base, 0.0));
        c.add(new porteBagage(base, 0.0));

        assertEquals(225.0, c.getPrix(), 0.000001);
    }

    @Test
    public void testConstructeurAvecListeIgnoreLesNull() {
        element base = new FakeElement("velo", 10.0);
        ArrayList<Decorator> list = new ArrayList<>();
        list.add(null);
        list.add(new panier(base, 0.0));
        list.add(null);

        composite c = new composite(list);
        assertEquals(1, c.getDecorators().size());
    }
}
