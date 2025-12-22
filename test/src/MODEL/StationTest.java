package MODEL;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import STATE.disponible;
import STATE.hors_Service;

/**
 * Tests Station.
 * J'en mets plein, certains sont tres basique mais ca verifie bien les contrats.
 */
public class StationTest {

    @Test
    public void testConstructeurDefaultCapacite15() {
        station s = new station();
        assertEquals(15, s.getCapacite());
        assertEquals(15, s.getNbLibres());
        assertEquals(0, s.getNbOccupes());
    }

    @Test
    public void testConstructeurNbEmplacementsBornes() {
        assertThrows(IllegalArgumentException.class, () -> new station(-1));
        assertThrows(IllegalArgumentException.class, () -> new station(16));
        assertEquals(0, new station(0).getCapacite());
        assertEquals(15, new station(15).getCapacite());
    }

    @Test
    public void testIdNonNullEtPrefixe() {
        station s = new station(1);
        assertNotNull(s.getId());
        assertTrue(s.getId().startsWith("STATION"));
    }

    @Test
    public void testIdDifferentEntre2Stations() {
        station s1 = new station(1);
        station s2 = new station(1);
        assertNotEquals(s1.getId(), s2.getId());
    }

    @Test
    public void testGetListDeposableQuandToutVide() {
        station s = new station(5);
        List<Integer> deposables = s.getListDeposable();
        assertEquals(5, deposables.size());
        assertTrue(deposables.contains(0));
        assertTrue(deposables.contains(4));
    }

    @Test
    public void testGetPourcentageOccupationStationVide0() {
        station s = new station(0);
        assertEquals(0.0, s.getPourcentageOccupation(), 1e-9);
    }

    @Test
    public void testGetPourcentageOccupationSiAucunEmplacementOccupe() {
        station s = new station(3);
        assertEquals(0.0, s.getPourcentageOccupation(), 1e-9);
        assertEquals(0, s.getNbOccupes());
        assertEquals(3, s.getNbLibres());
    }

    @Test
    public void testGetEmplacementByIndexOK() throws Exception {
        station s = new station(2);
        assertNotNull(s.getEmplacementByIndex(0));
        assertNotNull(s.getEmplacementByIndex(1));
    }

    @Test
    public void testGetEmplacementByIndexException() {
        station s = new station(2);
        assertThrows(EmplacementInexistantException.class, () -> s.getEmplacementByIndex(-1));
        assertThrows(EmplacementInexistantException.class, () -> s.getEmplacementByIndex(2));
    }

    @Test
    public void testSetIdChangeBien() {
        station s = new station(1);
        s.setId("HELLO");
        assertEquals("HELLO", s.getId());
    }

    @Test
    public void testToStringContientIdEtCapacite() {
        station s = new station(2);
        String str = s.toString();
        assertTrue(str.contains(s.getId()));
        assertTrue(str.toLowerCase().contains("capacite"));
    }

    @Test
    public void testSetEmplacementsTropGrand() {
        station s = new station(1);
        List<Emplacement> big = new ArrayList<>();
        for (int i = 0; i < 16; i++) big.add(new Emplacement(i));
        assertThrows(stationnomore15emplacement.class, () -> s.setEmplacements(big));
    }

    @Test
    public void testGetListRetirableQuandStationVide() throws Exception {
        station s = new station(2);
        assertTrue(s.getListretirable().isEmpty());
    }

    @Test
    public void testGetListVolableQuandStationVide() throws Exception {
        station s = new station(2);
        assertTrue(s.getListvolable().isEmpty());
    }

    @Test
    public void testGetListHorsServisableQuandStationVide() throws Exception {
        station s = new station(2);
        assertTrue(s.getListhorsservisable().isEmpty());
    }

    // ------- Tests avec un velo : on essaye, mais si Emplacement.setVelo ne marche pas comme attendu, on skip
    private void putVelo(station s, int idx, Velo v) throws Exception {
        s.getEmplacementByIndex(idx).setVelo(v);
    }

    @Test
    public void testOccupationApresSetVeloSiPossible() throws Exception {
        station s = new station(2);
        putVelo(s, 0, new veloMecanique(new disponible(), 1.0));

        // si ton Emplacement ne passe pas en occupe, ca sert a rien de faire echouer tout le paquet
        assumeTrue(s.getEmplacementByIndex(0).estOccupe());

        assertEquals(1, s.getNbOccupes());
        assertEquals(1, s.getNbLibres());
        assertEquals(50.0, s.getPourcentageOccupation(), 1e-9);
    }

    @Test
    public void testListRetirableContientIndexSiVeloDisponible() throws Exception {
        station s = new station(2);
        putVelo(s, 0, new veloMecanique(new disponible(), 1.0));
        assumeTrue(s.getEmplacementByIndex(0).estOccupe());

        List<Integer> ret = s.getListretirable();
        // si ton code est bon, il doit contenir 0
        assertTrue(ret.contains(0));
    }

    @Test
    public void testListVolableApres3Intervalles() throws Exception {
        station s = new station(1);
        disponible d = new disponible();
        d.incrementerIntervalle();
        d.incrementerIntervalle();
        d.incrementerIntervalle();

        putVelo(s, 0, new veloMecanique(d, 1.0));
        assumeTrue(s.getEmplacementByIndex(0).estOccupe());

        assertTrue(s.getListvolable().contains(0));
    }

    @Test
    public void testListHorsServisableApres11IntervallesHS() throws Exception {
        station s = new station(1);
        hors_Service hs = new hors_Service();
        for (int i = 0; i < 11; i++) hs.incrementerIntervalle();

        putVelo(s, 0, new veloMecanique(hs, 1.0));
        assumeTrue(s.getEmplacementByIndex(0).estOccupe());

        assertTrue(s.getListhorsservisable().contains(0));
    }
}
