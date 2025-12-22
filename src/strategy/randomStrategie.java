package STRATEGY;

import java.util.List;
import java.util.Random;

import MODEL.plan;
import MODEL.station;

/*
 * Strategie aleatoire.
 *
 * On choisit des stations au hasard et on essaye
 * de deplacer des velos tant que c'est possible.
 *
 * Cette strategie est simple et pas optimale
 * mais elle retourne toujours un plan faisable.
 * elle est energivore et se fait sansreelle comprehension
 */
public class randomStrategie implements strategie_distribution {

    private Random random = new Random();

    @Override
    public plan getPlanDistribution(List<station> stations) {

        plan p = new plan();

        if (stations == null || stations.size() < 2) {
            return p;
        }

        for (int i = 0; i < 30; i++) {

            station source = stations.get(random.nextInt(stations.size()));
            station dest = stations.get(random.nextInt(stations.size()));

            if (source == dest) continue;

            if (source.getNbOccupes() > 0 && dest.getNbLibres() > 0) {
                p.addTransfert(
                    source.getId(),
                    dest.getId(),
                    1,
                    "random"
                );
            }
        }

        return p;
    }
}
