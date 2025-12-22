package STRATEGY;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import MODEL.plan;
import MODEL.station;

public class TestRandomStrategie {

    @Test
    void retourneUnPlanVide_siListeNull() {
        randomStrategie strategie = new randomStrategie();

        plan p = strategie.getPlanDistribution(null);

        assertNotNull(p);
        assertTrue(p.estVide(), "Le plan doit être vide si la liste est null.");
    }

    @Test
    void actionsToujoursCoherentes_siTransfertPossible() {
        randomStrategie strategie = new randomStrategie();

        // Source a des vélos, destination a des places
        station source = new StationFake("S1", 5, 0);
        station dest   = new StationFake("S2", 0, 5);

        plan p = strategie.getPlanDistribution(List.of(source, dest));

        assertNotNull(p);

        // aléatoire : peut être vide ou non
        for (plan.Action a : p.getActions()) {
            assertNotNull(a.idSource);
            assertNotNull(a.idDestination);
            assertNotEquals(a.idSource, a.idDestination, "Source et destination doivent être différentes.");
            assertTrue(a.nbVelos > 0, "Le nombre de vélos déplacés doit être > 0.");
            assertNotNull(a.commentaire);
        }
    }

    private static class StationFake extends station {
        private final String id;
        private final int nbOccupes;
        private final int nbLibres;

        public StationFake(String id, int nbOccupes, int nbLibres) {
            super();
            this.id = id;
            this.nbOccupes = nbOccupes;
            this.nbLibres = nbLibres;
        }

        @Override public String getId() { return id; }
        @Override public int getNbOccupes() { return nbOccupes; } // utilisé par randomStrategie :contentReference[oaicite:5]{index=5}
        @Override public int getNbLibres() { return nbLibres; }   // utilisé par randomStrategie :contentReference[oaicite:6]{index=6}
    }
}
