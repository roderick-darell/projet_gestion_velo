package OBSERVER;

import java.util.List;

import MODEL.station;

public class volEvent extends java.util.EventObject {

    private List<station> stationList;

    public volEvent(Object source) {
        super(source);
    }

    public List<station> getStationList() {
        return stationList;
    }

    public void setStationList(List<station> stationList) {
        this.stationList = stationList;
    }
}
