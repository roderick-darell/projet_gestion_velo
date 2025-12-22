package MODEL;

import java.util.List;

import STRATEGY.strategie_distribution;

public class centreControle {

    private java.util.List<station> stationList;
    private strategie_distribution strategie;

    public centreControle() {
    }

    public centreControle(List<station> stationList) {
        this.stationList = stationList;
    }

    public List<station> getStationList() {
        return stationList;
    }

    public void setStationList(List<station> stationList) {
        this.stationList = stationList;
    }

    public strategie_distribution getStrategie() {
        return strategie;
    }

    public void setStrategie(strategie_distribution strategie) {
        this.strategie = strategie;
    }

    public void distribute() {
    }
}
