package MODEL;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import STATE.DoublonEtatException;
import STATE.disponible;
import VISITOR.abstractVisitor;

/**
 * Tests vite fait pour Velo + ses sous classes.
 * Je fais ca a la va vite m
 */
public class VeloTest {

    /**
     * visitor simple pour tester accept()
     * on check juste si visit() est bien appelé
     */
    private static class VisitorOk extends abstractVisitor {
        boolean called = false;
        Velo last = null;

        @Override
        public void visit(Velo v) throws DoublonEtatException {
            called = true;
            last = v;
        }
    }

    /**
     * v
     */
    private static class VisitorBoom extends abstractVisitor {
        @Override
        public void visit(Velo v) throws DoublonEtatException {
            throw new DoublonEtatException("boom");
        }
    }

    @Test
    public void testIdIncrementeEtPrefixe() {
        Velo v1 = new veloMecanique(new disponible(), 1.2);
        Velo v2 = new veloMecanique(new disponible(), 1.2);
        Velo e1 = new veloElectrique(new disponible(), 2.0);

        assertTrue(v1.getId().startsWith("VMECA"));
        assertTrue(v2.getId().startsWith("VMECA"));
        assertTrue(e1.getId().startsWith("VELEC"));

        // normalement compteur -> ids differents
        assertNotEquals(v1.getId(), v2.getId());
    }

    @Test
    public void testGetPrixRetourneBienLePrixBase() {
        Velo v = new veloElectrique(new disponible(), 3.5);

        assertEquals(3.5, v.getPrix(), 1e-9);

        v.setPrixBase(9.9);
        assertEquals(9.9, v.getPrix(), 1e-9);
    }

    @Test
    public void testAcceptAppelleLeVisitor() throws Exception {
        Velo v = new veloMecanique(new disponible(), 1.0);
        VisitorOk vis = new VisitorOk();

        v.accept(vis);

        assertTrue(vis.called);
        assertSame(v, vis.last);
    }

    @Test
    public void testAcceptPropageException() {
        Velo v = new veloMecanique(new disponible(), 1.0);
        VisitorBoom vis = new VisitorBoom();

        assertThrows(DoublonEtatException.class, () -> v.accept(vis));
    }

    @Test
    public void testAcceptNull() {
        Velo v = new veloMecanique(new disponible(), 1.0);

        
        assertThrows(IllegalArgumentException.class, () -> v.accept(null));
    }
}
