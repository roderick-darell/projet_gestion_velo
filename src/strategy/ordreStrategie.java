package STRATEGY;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import MODEL.plan;
import MODEL.station;

/*
 * Strategie basee sur l'ordre des stations.
 *
 * Principe :
 *  - on calcule le pourcentage d'occupation de chaque station
 *  - on trie les stations de la plus chargee a la moins chargee
 *  - la premiere donne a la derniere
 *  - la deuxieme donne a l'avant derniere
 *  - etc
 *
 * L'objectif est d'equilibrer le reseau de facon logique.
 */
public class ordreStrategie implements strategie_distribution {

    @Override
    public plan getPlanDistribution(List<station> stations) {

        plan p = new plan();

        if (stations == null || stations.size() < 2) {
            return p;
        }

        // on copies  la liste pour cc pas modfv ifier l'originale
        List<station> sorted = new ArrayList<>(stations);

        // ici je trie les station par ordre de croisantd'occupation 
        sorted.sort(
            Comparator.comparingDouble(station::getPourcentageOccupation).reversed()
        );

        int i = 0;
        int j = sorted.size() - 1;

        while (i < j) {
            station source = sorted.get(i);
            station dest = sorted.get(j);

            int velosDispo = source.getNbOccupes();
            int placesLibres = dest.getNbLibres();

            int aDeplacer = Math.min(velosDispo, placesLibres);

            if (aDeplacer > 0) {
                p.addTransfert(
                    source.getId(),
                    dest.getId(),
                    aDeplacer,
                    "equilibrage par ordre"
                );
            }

            i++;
            j--;
        }

        return p;
    }
}
