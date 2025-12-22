package MODEL;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import STATE.DoublonEtatException;
import STRATEGY.strategie_distribution;
import VISITOR.abstractVisitorCentreControle;

/**
 * Centre de contrôle.
 *
 * <p>Stocke les stations, stocke une stratégie, et produit un plan de distribution.</p>
 * <p>Plus tard avec Observer : addStation/removeStation seront l'endroit naturel pour attach/detach.</p>
 */
public class centreControle {

    private List<station> stationList = new ArrayList<>();
    private strategie_distribution strategie;

    public centreControle() {}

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
    c.visit(this);
}
}
