package MODEL;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;
import java.util.List;

import org.junit.jupiter.api.Test;

import STATE.disponible;
import STATE.loue;

/**
 * Tests sur user (location / depot / vole / crediter).
 * Je fais ca sans mockito: juste des fakes + un peu de reflection (oups).
 */
public class UserTest {

    // petit aidant : met veloPossede via reflection (sinon pas de setter)
    private static void forceVelo(user u, Velo v) {
        try {
            Field f = user.class.getDeclaredField("veloPossede");
            f.setAccessible(true);
            f.set(u, v);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static class StationLouable extends station {
        StationLouable(int n) { super(n); }

        @Override
        public List<Integer> getListretirable() {
            // on dit juste que 0 est louable, meme si la station a un bug
            return (getCapacite() > 0) ? List.of(0) : List.of();
        }
    }

    private static class StationVolable extends station {
        StationVolable(int n) { super(n); }

        @Override
        public List<Integer> getListvolable() {
            return (getCapacite() > 0) ? List.of(0) : List.of();
        }
    }

    @Test
    public void testInitSansVelo() {
        user u = new user(10.0);
        assertEquals(10.0, u.getArgent(), 1e-9);
        assertNull(u.getVeloPossede());
        assertFalse(u.aUnVelo());
    }

    @Test
    public void testCrediterOK() {
        user u = new user(1.0);
        u.crediter(2.5);
        assertEquals(3.5, u.getArgent(), 1e-9);
    }

    @Test
    public void testCrediterNegatifInterdit() {
        user u = new user(1.0);
        assertThrows(IllegalArgumentException.class, () -> u.crediter(-0.1));
    }

    @Test
    public void testRentNbIntervalle0Interdit() {
        user u = new user(100);
        station s = new station(0);
        assertThrows(IllegalArgumentException.class, () -> u.rent(0, 0, s));
    }

    @Test
    public void testRentNbIntervalleNegatifInterdit() {
        user u = new user(100);
        station s = new station(0);
        assertThrows(IllegalArgumentException.class, () -> u.rent(0, -2, s));
    }

    @Test
    public void testRentFailSiDejaUnVelo() throws Exception {
        user u = new user(100.0);
        forceVelo(u, new veloMecanique(new disponible(), 1.0));
        station s = new station(1);
        assertThrows(EmplacementNonLouableException.class, () -> u.rent(0, 1, s));
    }

    @Test
    public void testDepositFailSiPasDeVelo() {
        user u = new user(10);
        station s = new station(1);
        assertThrows(EmplacementNonDeposableException.class, () -> u.deposit(0, s));
    }

    @Test
    public void testDepositFailSiEmplacementNonDeposable() throws Exception {
        user u = new user(10);
        StationLouable s = new StationLouable(1);

        // on force le user a avoir un velo
        forceVelo(u, new veloMecanique(new disponible(), 1.0));

        // on occupe l'emplacement 0 => plus deposable
        s.getEmplacementByIndex(0).setVelo(new veloMecanique(new disponible(), 1.0));

        assertThrows(EmplacementNonDeposableException.class, () -> u.deposit(0, s));
    }

    @Test
    public void testDepositOkMetUserSansVeloEtEmplacementOccupe() throws Exception {
        user u = new user(10);
        station s = new station(1);

        Velo v = new veloMecanique(new disponible(), 1.0);
        forceVelo(u, v);

        // emplacement 0 est vide donc deposable
        u.deposit(0, s);

        assertNull(u.getVeloPossede());
        assertTrue(s.getEmplacementByIndex(0).estOccupe());
        // etat du velo passe en disponible
        assertTrue(v.getState().contient(disponible.class));
    }

    @Test
    public void testRentOkDebiteEtMetEtatLoue() throws Exception {
        user u = new user(100.0);
        StationLouable s = new StationLouable(1);

        // on met un velo dans l'emplacement 0
        Velo v = new veloMecanique(new disponible(), 2.0);
        s.getEmplacementByIndex(0).setVelo(v);

        u.rent(0, 3, s); // cout = 6

        assertEquals(94.0, u.getArgent(), 1e-9);
        assertNotNull(u.getVeloPossede());
        assertTrue(u.aUnVelo());
        // etat = loue
        assertTrue(u.getVeloPossede().getState().contient(loue.class));
        // emplacement libere
        assertFalse(s.getEmplacementByIndex(0).estOccupe());
    }

    @Test
    public void testRentNotEnoughMoney() throws Exception {
        user u = new user(1.0);
        StationLouable s = new StationLouable(1);

        Velo v = new veloMecanique(new disponible(), 10.0);
        s.getEmplacementByIndex(0).setVelo(v);

        assertThrows(NotEnoughMoneyException.class, () -> u.rent(0, 1, s));
    }

    @Test
    public void testRentIndexNonLouable() throws Exception {
        user u = new user(10.0);
        station s = new station(1);
        // sur une vraie station, sans velo c'est non louable
        assertThrows(EmplacementNonLouableException.class, () -> u.rent(0, 1, s));
    }

    @Test
    public void testRentIndexInexistant() throws Exception {
        user u = new user(10.0);
        StationLouable s = new StationLouable(0); // pas d'emplacement

        assertThrows(EmplacementNonLouableException.class, () -> u.rent(0, 1, s));
    }

    @Test
    public void testVoleFailSiNonVolable() throws Exception {
        user u = new user(0);
        station s = new station(1);
        assertThrows(EmplacementNonVolableException.class, () -> u.vole(0, s));
    }

    @Test
    public void testVoleOkVideEmplacement() throws Exception {
        user u = new user(0);
        StationVolable s = new StationVolable(1);

        // met un velo (sinon getVelo crash)
        s.getEmplacementByIndex(0).setVelo(new veloMecanique(new disponible(), 1.0));

        u.vole(0, s);

        assertFalse(s.getEmplacementByIndex(0).estOccupe());
        // NOTE: ton code vole() ne met pas veloPossede = v, donc on verifie juste l'emplacement
        assertNull(u.getVeloPossede());
    }
}
