package observer;

import java.util.List;
import model.station;

public class retraitEvent extends java.util.EventObject {

    private List<station> stationList;

    public retraitEvent(Object source) {
        super(source);
    }

    public List<station> getStationList() {
        return stationList;
    }

    public void setStationList(List<station> stationList) {
        this.stationList = stationList;
    }
}
