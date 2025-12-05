package observer;

import java.util.ArrayList;
import java.util.List;

public class observable {

    private List<observer> observers;

    public observable() {
        this.observers = new ArrayList<>();
    }

    public List<observer> getObservers() {
        return observers;
    }

    public void setObservers(List<observer> observers) {
        this.observers = observers;
    }

    public void addObserver(observer o) {
        observers.add(o);
    }

    public void removeObserver(observer o) {
        observers.remove(o);
    }

    public void fireobserver() {
    }
}
