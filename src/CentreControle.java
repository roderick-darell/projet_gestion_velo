import java.util.List;
import java.util.ArrayList;


public class CentreControle implements Observateur {

    private List<Station> stations;

    public CentreControle() {
    }

    public CentreControle(List<Station> stations) {
        this.stations = stations;
    }

    public List<Station> getStations() {
        return stations;
    }

    public void setStations(List<Station> stations) {
        this.stations = stations;
    }

    @Override
    public void update(Station station, Evenement evenement) {
    }
}

