package MODEL;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import OBSERVER.StationEvent;
import OBSERVER.StationListener;
import STATE.DoublonEtatException;
import STRATEGY.strategie_distribution;
import VISITOR.abstractVisitorCentreControle;
import VISITOR.distributeur;

/**
 * Centre de contrôle.
 *
 * Stocke les stations, stocke une stratégie, et produit un plan de distribution.
 * Plus tard avec Observer : addStation/removeStation seront l'endroit naturel pour attach/detach.
 */
public class centreControle  implements StationListener{

    private List<station> stationList = new ArrayList<>();
    private strategie_distribution strategie;

    public centreControle() {
        
    }

    public centreControle(List<station> stationList) {
        if (stationList != null) this.stationList = new ArrayList<>(stationList);
        
    }

    public List<station> getStationList() {
        return Collections.unmodifiableList(stationList);
    }

    public void setStationList(List<station> stationList) {
        this.stationList = (stationList == null) ? new ArrayList<>() : new ArrayList<>(stationList);
    }

    public strategie_distribution getStrategie() { return strategie; }
    public void setStrategie(strategie_distribution strategie) { this.strategie = strategie; }

    /**
     * Calcule un plan de distribution via la stratégie courante.
     * @return un plan (jamais null). Si aucune stratégie -> plan vide.
     */
    public plan distribute() {
        if (strategie == null) return new plan();
        return strategie.getPlanDistribution(stationList);
    }
    public void accept(abstractVisitorCentreControle c) throws PlanInvalideException, StationIntrouvableException, DistributionImpossibleException, empltyEmplacementExeption, EmplacementInexistantException, DoublonEtatException {
        c.visit(this);}



   

    // pour agir a la fin : on accumule les changements
    private final Set<String> stationsQuiOntBouge = new HashSet<>();

    // pour savoir si station reste vide/pleine trop longtemps
    private final Map<String, Integer> fullConsec = new HashMap<>();
    private final Map<String, Integer> emptyConsec = new HashMap<>();

    public void addStation(station s) {
        if (s == null) return;
        stationList.add(s);
        s.addStationListener(this); // abonnement  a       Observer
    }
    @Override
public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("CentreControle : nbStations=").append(stationList == null ? 0 : stationList.size()).append("\n");

    if (stationList != null) {
        for (station s : stationList) {
            sb.append(s.toString()).append("\n");
        }
    }
    return sb.toString();
}


    

   

    @Override
    public void stationChanged(StationEvent e) {
        // on marque juste, on agit pas ici
        stationsQuiOntBouge.add(e.getSource().getId());
    }

    // appelee a la fin du tour (fin interval)
// return true si redistribution declenchée
public boolean finIntervalle(distributeur distributeur)
        throws PlanInvalideException, StationIntrouvableException, DistributionImpossibleException,
               empltyEmplacementExeption, EmplacementInexistantException, DoublonEtatException {

    // 1) mettre a jour compteurs plein/ vide trop longtemps
    for (station s : stationList) {
        String id = s.getId();

        double occ = s.getPourcentageOccupation();

        if (occ <= 0.0001) {
            emptyConsec.put(id, emptyConsec.getOrDefault(id, 0) + 1);
        } else {
            emptyConsec.put(id, 0);
        }

        if (occ >= 99.999) {
            fullConsec.put(id, fullConsec.getOrDefault(id, 0) + 1);
        } else {
            fullConsec.put(id, 0);
        }
    }

    // 2) decide redistribution si une station reste vide/pleine > 2 intervalles
    boolean needRedistribution = false;
    for (station s : stationList) {
        String id = s.getId();
        if (emptyConsec.getOrDefault(id, 0) > 2 || fullConsec.getOrDefault(id, 0) > 2) {
            needRedistribution = true;
            break;
        }
    }

    boolean redistributionFaite = false;

    // 3) si besoin -> distribution via strategie + distributeur
    if (needRedistribution && strategie != null && distributeur != null) {
        System.out.println("DISTRIBUTEUR: intervention (redistribution demandee) strategie=" 
        + strategie.getClass().getSimpleName());

        distributeur.visit(this);

        redistributionFaite = true;
    }

    // 4) reset le buffer
    stationsQuiOntBouge.clear();

    return redistributionFaite;
}





    
}



