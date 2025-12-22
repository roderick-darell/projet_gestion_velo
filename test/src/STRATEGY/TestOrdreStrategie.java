package STRATEGY;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import MODEL.plan;
import MODEL.station;

public class TestOrdreStrategie {

    @Test
    void retourneUnPlanVide_siListeNull() {
        ordreStrategie strategie = new ordreStrategie();

        plan p = strategie.getPlanDistribution(null);

        assertNotNull(p);
        assertTrue(p.estVide(), "Le plan doit être vide si la liste est null.");
    }

    @Test
    void retourneUnPlanVide_siMoinsDeDeuxStations() {
        ordreStrategie strategie = new ordreStrategie();

        plan p = strategie.getPlanDistribution(List.of(new StationFake("S1", 5, 0)));

        assertNotNull(p);
        assertTrue(p.estVide(), "Le plan doit être vide si on a moins de 2 stations.");
    }

    @Test
    void deplaceDeLaPlusPleineVersLaPlusVide() {
        ordreStrategie strategie = new ordreStrategie();

        station pleine = new StationFake("S_PLEINE", 10, 0); // 10 vélos, 0 place
        station vide   = new StationFake("S_VIDE",   0, 10); // 0 vélo, 10 places

        // on met volontairement dans un ordre "non trié"
        plan p = strategie.getPlanDistribution(List.of(vide, pleine));

        assertNotNull(p);
        assertFalse(p.estVide(), "Le plan ne doit pas être vide : un transfert est possible.");

        assertEquals(1, p.getActions().size(), "On attend une seule action.");
        plan.Action a = p.getActions().get(0);

        assertEquals("S_PLEINE", a.idSource);
        assertEquals("S_VIDE", a.idDestination);
        assertEquals(10, a.nbVelos); // min(10,10)
        assertTrue(a.commentaire.toLowerCase().contains("ordre"));
    }

    /**
     * Station fake : on ne gère pas de vrais emplacements,
     * on donne juste les infos utilisées par la stratégie.
     */
    private static class StationFake extends station {
        private final String id;
        private final int nbOccupes;
        private final int nbLibres;

        public StationFake(String id, int nbOccupes, int nbLibres) {
            super(); // constructeur station() existe chez toi :contentReference[oaicite:1]{index=1}
            this.id = id;
            this.nbOccupes = nbOccupes;
            this.nbLibres = nbLibres;
        }

        @Override public String getId() { return id; }

        @Override public int getNbOccupes() { return nbOccupes; } // utilisé par ordreStrategie :contentReference[oaicite:2]{index=2}
        @Override public int getNbLibres() { return nbLibres; }   // utilisé par ordreStrategie :contentReference[oaicite:3]{index=3}

        @Override
        public double getPourcentageOccupation() { // utilisé dans le tri :contentReference[oaicite:4]{index=4}
            int cap = nbOccupes + nbLibres;
            return (cap == 0) ? 0.0 : (nbOccupes * 100.0) / cap;
        }
    }
}
