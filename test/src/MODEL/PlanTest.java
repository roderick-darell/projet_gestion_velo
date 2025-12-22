package MODEL;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Tests du plan.
 * Plein de mini tests (un peu a l'arrache) mais utiles.
 */
public class PlanTest {

    @Test
    public void testPlanVideAuDepart() {
        plan p = new plan();
        assertTrue(p.estVide());
        assertNotNull(p.getActions());
        assertEquals(0, p.getActions().size());
        assertTrue(p.toString().toLowerCase().contains("vide"));
    }

    @Test
    public void testAddTransfertIgnoreNbVelosZero() {
        plan p = new plan();
        p.addTransfert("A", "B", 0, "rien");
        assertTrue(p.estVide());
    }

    @Test
    public void testAddTransfertIgnoreNbVelosNegatif() {
        plan p = new plan();
        p.addTransfert("A", "B", -3, "neg");
        assertTrue(p.estVide());
    }

    @Test
    public void testAddTransfertAjouteUneAction() {
        plan p = new plan();
        p.addTransfert("S1", "S2", 2, "go");
        assertFalse(p.estVide());
        assertEquals(1, p.getActions().size());
    }

    @Test
    public void testActionContenuChamps() {
        plan p = new plan();
        p.addTransfert("SRC", "DST", 5, "test");
        plan.Action a = p.getActions().get(0);

        assertEquals("SRC", a.idSource);
        assertEquals("DST", a.idDestination);
        assertEquals(5, a.nbVelos);
        assertEquals("test", a.commentaire);
    }

    @Test
    public void testToStringContientStations() {
        plan p = new plan();
        p.addTransfert("AAA", "BBB", 1, "ok");
        String s = p.toString();
        assertTrue(s.contains("AAA"));
        assertTrue(s.contains("BBB"));
    }

    @Test
    public void testToStringNumerotation() {
        plan p = new plan();
        p.addTransfert("A", "B", 1, "1");
        p.addTransfert("B", "C", 2, "2");
        String s = p.toString();
        assertTrue(s.contains("1)"));
        assertTrue(s.contains("2)"));
    }

    @Test
    public void testGetActionsRetourneListeModifiable() {
        plan p = new plan();
        List<plan.Action> actions = p.getActions();
        actions.add(new plan.Action("X", "Y", 1, "hack"));
        assertEquals(1, p.getActions().size());
        assertEquals("X", p.getActions().get(0).idSource);
    }

    @Test
    public void testActionToStringFormatBasique() {
        plan.Action a = new plan.Action("S", "D", 3, "coucou");
        String s = a.toString();
        assertTrue(s.contains("S"));
        assertTrue(s.contains("D"));
        assertTrue(s.contains("3"));
    }

    @Test
    public void testPlusieursActionsOrdre() {
        plan p = new plan();
        p.addTransfert("A", "B", 1, "x");
        p.addTransfert("C", "D", 2, "y");

        assertEquals("A", p.getActions().get(0).idSource);
        assertEquals("C", p.getActions().get(1).idSource);
    }

    @Test
    public void testAddTransfertCommentaireNullOk() {
        plan p = new plan();
        p.addTransfert("A", "B", 1, null);
        assertFalse(p.estVide());
        assertNull(p.getActions().get(0).commentaire);
    }

    @Test
    public void testAddTransfertSourceNullOk() {
        plan p = new plan();
        p.addTransfert(null, "B", 1, "c");
        assertFalse(p.estVide());
        assertNull(p.getActions().get(0).idSource);
    }

    @Test
    public void testAddTransfertDestNullOk() {
        plan p = new plan();
        p.addTransfert("A", null, 1, "c");
        assertFalse(p.estVide());
        assertNull(p.getActions().get(0).idDestination);
    }

    @Test
    public void testEstVideApresAjoutEtSuppressionManuelle() {
        plan p = new plan();
        p.addTransfert("A", "B", 1, "c");
        assertFalse(p.estVide());
        p.getActions().clear(); // liste exposed, donc possible
        assertTrue(p.estVide());
    }
}
